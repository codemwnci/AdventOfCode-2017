import java.io.File

fun main() {
    Day13().puzzle1()
    Day13().puzzle2()
}

class Day13 {
    private val file = File("inputs/day13.txt")

    fun puzzle1() {
        val layers = file.readLines().map { it.split(": ").let { it[0].toInt() to it[1].toInt()  } }.toMap()

        var caught = 0
        (0 .. layers.keys.max()).forEach {
            val depth = layers.getOrDefault(it, 0)
            if (depth != 0 && isScannerAtStart(it, depth)) caught += it*depth
        }
        caught.printAnswer()
    }

    private fun isScannerAtStart(loop: Int, depth: Int) = loop % ((depth-1)*2) == 0

    fun puzzle2() {
        val layers = file.readLines().map { it.split(": ").let { it[0].toInt() to it[1].toInt() } }.toMap()

        var delay = 0
        while (true) {
            if (canPassThroughAll(layers, delay)) break
            else delay++
        }
        delay.printAnswer()
    }

    private fun canPassThroughAll(layers: Map<Int, Int>, delay: Int) =
         layers.all { (layer, depth) -> !isScannerAtStart(layer + delay, depth) }
}