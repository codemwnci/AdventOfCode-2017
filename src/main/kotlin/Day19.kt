import java.io.File

fun main() {
    Day19().puzzle1()
    Day19().puzzle2()
}

class Day19 {
    private val file = File("inputs/day19.txt")
    private val grid = file.readLines().map { it.toList() }

    enum class Dir(val dy: Int, val dx: Int) {
        N(-1, 0), E(0, 1), S(1, 0), W(0, -1)
    }

    fun puzzle1() {
        data class YX(val y: Int, val x: Int) {
            fun isValid() = y in grid.indices && x in grid[0].indices
            fun move(dir: Dir) = YX(y + dir.dy, x + dir.dx)
            fun getChar() = if (isValid()) grid[y][x] else ' '
        }

        var pos = YX(0, grid[0].indexOf('|'))
        var dir = Dir.S
        val letters = mutableListOf<Char>()
        var steps = 1

        while (true) {
            val currentChar = pos.getChar()

            if (currentChar.isLetter()) letters.add(currentChar)

            // If we hit a +, we need to turn
            if (currentChar == '+') {
                val possibleDirs = when (dir) {
                    Dir.N, Dir.S -> listOf(Dir.E, Dir.W)
                    Dir.E, Dir.W -> listOf(Dir.N, Dir.S)
                }

                for (newDir in possibleDirs) {
                    if (pos.move(newDir).getChar() != ' ') {
                        dir = newDir
                        break
                    }
                }
            }

            val nextPos = pos.move(dir)
            if (!nextPos.isValid() || nextPos.getChar() == ' ') break

            pos = nextPos
            steps++
        }

        letters.joinToString("").printAnswer("Part 1")
        steps.printAnswer("Part 2")
    }


    fun puzzle2() {

    }
}