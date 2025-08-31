import java.io.File

fun main() {
    Day16().puzzle1()
    Day16().puzzle2()
}

class Day16 {
    private val file = File("inputs/day16.txt")
    private val progs = mutableListOf("a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p")
    private val moves = file.readText().trim().split(",")

    fun List<String>.joined() = this.joinToString("")

    private fun danceOnce() {
        fun swap(indexA:Int, indexB:Int) {
            val oldA = progs[indexA]
            progs[indexA] = progs[indexB]
            progs[indexB] = oldA
        }

        moves.forEach {
            when(it[0]) {
                's' -> {
                    repeat(it.drop(1).toInt()) {
                        progs.add(0, progs.removeLast())
                    }
                }
                'x' -> {
                    val (a, b) = it.drop(1).split("/").map { it.toInt() }
                    swap(a, b)
                }
                'p' -> {
                    val (a, b) = it.drop(1).split("/").map { progs.indexOf(it) }
                    swap(a, b)
                }
            }
        }
    }

    fun puzzle1() {
        danceOnce()
        progs.joined().printAnswer()
    }

    fun puzzle2() {
        val seen = mutableMapOf<String, Int>()
        val totalIterations = 1_000_000_000

        for (i in 0 until totalIterations) {
            danceOnce()
            // As soon as we find a loop, skip over all those loops up to 1 billion
            // the just dance the final remaining dances to get to exactly 1 billion
            // to save unnecessary calcs
            if (progs.joined() in seen) {
                val cycleStart = seen[progs.joined()]!!
                val cycleLength = i + 1 - cycleStart
                val remaining = (totalIterations - cycleStart) % cycleLength

                repeat(remaining) { danceOnce() }
                break
            }
            seen[progs.joined()] = i + 1
        }
        progs.joined().printAnswer()
    }
}