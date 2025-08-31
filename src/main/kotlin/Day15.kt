import java.io.File

fun main() {
    Day15().puzzle1()
    Day15().puzzle2()
}

class Day15 {
    private val file = File("inputs/day15.txt")

    private fun last16Bits(value: Long) = value.toString(2).takeLast(16)

    fun puzzle1() {
        val (a, b) = file.readLines().map { it.substringAfter("with ").toLong() }

        (0 until 40_000_000).fold(Triple(a, b, 0)) { (a, b, count), _ ->
            val newA = (a * 16807) % 2147483647
            val newB = (b * 48271) % 2147483647
            Triple(newA, newB, if (last16Bits(newA) == last16Bits(newB)) count+1 else count)
        }.let { (_,_,count) ->
            count.printAnswer()
        }

    }

    fun puzzle2() {
        val (a, b) = file.readLines().map { it.substringAfter("with ").toLong() }

        val seqA = generateSequence(a) { (it * 16807) % 2147483647 }.drop(1).filter { it % 4 == 0L }
        val seqB = generateSequence(b) { (it * 48271) % 2147483647 }.drop(1).filter { it % 8 == 0L }

        seqA.zip(seqB).take(5_000_000)
            .count { (genA, genB) -> last16Bits(genA) == last16Bits(genB) }
            .printAnswer()
    }
}