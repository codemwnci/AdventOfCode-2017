import java.io.File

fun main() {
    Day22().puzzle1()
    Day22().puzzle2()
}

class Day22 {
    private val file = File("inputs/day22.txt")

    enum class Dir(val dy: Int, val dx: Int) {
        N(-1, 0), E(0, 1), S(1, 0), W(0, -1);
        fun turnLeft() = when(this) {
            N -> W
            E -> N
            S -> E
            W -> S
        }
        fun turnRight() = when(this) {
            N -> E
            E -> S
            S -> W
            W -> N
        }
        fun reverse()= when(this) {
            N -> S
            E -> W
            S -> N
            W -> E
        }
    }

    data class YX(val y: Int, val x: Int) {
        fun move(dir: Dir) = YX(y + dir.dy, x + dir.dx)
    }


    fun puzzle1() {
        val infected = file.readLines().flatMapIndexed { y, l -> l.mapIndexedNotNull { x, c -> if (c == '#') YX(y,x) else null } }.toMutableSet()

        var pos = YX(12, 12)
        var dir = Dir.N
        var count = 0

        repeat(10_000) {
            if (pos in infected) {
                dir = dir.turnRight()
                infected.remove(pos)
            }
            else {
                dir = dir.turnLeft()
                infected.add(pos)
                count++
            }
            pos = pos.move(dir)
        }

        count.printAnswer()
    }

    enum class State { INFECTED, WEAK, FLAGGED }
    fun puzzle2() {

        val infected = file.readLines().flatMapIndexed { y, l -> l.mapIndexedNotNull { x, c -> if (c == '#') YX(y,x) to State.INFECTED else null } }.toMap().toMutableMap()

        var pos = YX(12, 12)
        var dir = Dir.N
        var count = 0

        repeat(10_000_000) {
            when(infected.get(pos)) {
                State.INFECTED -> {
                    dir = dir.turnRight()
                    infected[pos] = State.FLAGGED
                }
                State.WEAK -> {
                    infected[pos] = State.INFECTED
                    count++
                }
                State.FLAGGED -> {
                    dir = dir.reverse()
                    infected.remove(pos)
                }
                null -> {
                    dir = dir.turnLeft()
                    infected[pos] = State.WEAK
                }
            }
            pos = pos.move(dir)
        }

        count.printAnswer()
    }
}