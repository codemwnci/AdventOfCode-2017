import java.io.File
import java.lang.Error

fun main() {
    Day10().puzzle1()
    Day10().puzzle2()
}

fun <T> List<T>.circularSubList(from: Int, length: Int) =
    (from % this.size).let { from ->
        if (this.size < length) throw Error("Length requested is greater than the size of the list")
        else if (this.size > from + length) this.subList(from, from + length)
        else this.subList(from, this.size) + this.subList(0, length - (this.size - from))
    }

fun <T> List<T>.circularReplace(from: Int, replaceWith: List<T>): List<T> =
    if (this.size < replaceWith.size) throw Error("Length to replace is greater than the size of the list")
    else this.toMutableList().apply {
        replaceWith.forEachIndexed { index, item ->
            val targetIndex = (from + index) % size
            this[targetIndex] = item
        }
    }.toList()

class Day10 {
    private val file = File("inputs/day10.txt")

    fun puzzle1() {
        val lengths = file.readText().trim().split(",").map { it.toInt() }
        val startList = buildList { repeat(256) { add(it) } }

        lengths.fold(Triple(startList, 0, 0)) { (list, pos, skip), len ->
            Triple(list.circularReplace(pos, list.circularSubList(pos, len).reversed()), pos + len + skip, skip+1)
        }.let { (endList, _, _) ->
            (endList[0].toLong() * endList[1]).printAnswer()
        }
    }

    fun puzzle2() {
        // Convert input to ASCII values and append standard suffix
        val lengths = file.readText().trim().map { it.code } + listOf(17, 31, 73, 47, 23)
        val startList = buildList { repeat(256) { add(it) } }

        (0..< 64).fold(Triple(startList, 0, 0)) { (list, pos, skip), _ ->
            lengths.fold(Triple(list, pos, skip)) { (list, pos, skip), len ->
                Triple(list.circularReplace(pos, list.circularSubList(pos, len).reversed()), pos + len + skip,skip + 1)
            }
        }.let { (sparseHash, _, _) ->
            val denseHash = sparseHash.chunked(16).map { block -> block.reduce { acc, num -> acc xor num } }
            val hexHash = denseHash.joinToString("") { it.toString(16).padStart(2, '0') }
            hexHash.printAnswer()
        }
    }
}