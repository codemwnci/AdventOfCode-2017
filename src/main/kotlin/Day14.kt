import java.io.File

fun main() {
    Day14().puzzle1()
    Day14().puzzle2()
}

class Day14 {
    private val file = File("inputs/day14.txt")
    data class YX(val y: Int, val x:Int) {
        fun neighbours() = listOf(YX(y-1, x), YX(y+1, x), YX(y, x-1), YX(y, x+1)).filter { it.x in 0..127 && it.y in 0..127 }
    }


    fun puzzle1() {
        val key = file.readText().trim()
        (0 until 128).sumOf {
            hexHash("$key-$it").sumOf { hexToBinary(it).count { it == '1' } }
        }.printAnswer()
    }

    fun puzzle2() {
        val key = file.readText().trim()
        val grid = (0 until 128).map {
            hexHash("$key-$it").flatMap { hexToBinary(it).toList() }
        }

        val processed = mutableListOf<YX>()
        var groups = 0
        repeat(128) { y -> repeat(128) { x ->
            val yx = YX(y, x)
            if (grid[y][x] != '0' && yx !in processed) {
                groups++
                processed += yx
                val dfs = ArrayDeque<YX>().apply { this.addAll(yx.neighbours()) }
                while (dfs.isNotEmpty()) {
                    val p = dfs.removeFirst()
                    if (grid[p.y][p.x] != '0' && p !in processed) {
                        processed += p
                        dfs.addAll(p.neighbours())
                    }
                }
            }
        } }

        groups.printAnswer()
    }


    private fun hexToBinary(hexChar: Char) =  hexChar.digitToInt(16).toString(2).padStart(4, '0')

    private fun hexHash(input: String): String {
        val lengths = input.trim().map { it.code } + listOf(17, 31, 73, 47, 23)
        val startList = buildList { repeat(256) { add(it) } }

        (0..< 64).fold(Triple(startList, 0, 0)) { (list, pos, skip), _ ->
            lengths.fold(Triple(list, pos, skip)) { (list, pos, skip), len ->
                Triple(list.circularReplace(pos, list.circularSubList(pos, len).reversed()), pos + len + skip,skip + 1)
            }
        }.let { (sparseHash, _, _) ->
            val denseHash = sparseHash.chunked(16).map { block -> block.reduce { acc, num -> acc xor num } }
            return denseHash.joinToString("") { it.toString(16).padStart(2, '0') }
        }
    }
}