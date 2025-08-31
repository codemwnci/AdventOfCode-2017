import java.io.File

fun main() {
    Day21().puzzle1()
    Day21().puzzle2()
}

class Day21 {
    private val file = File("inputs/day21.txt")
    private val rules = file.readLines().flatMap {
        it.split(" => ").let {(t, f) -> Pattern.parse(t, f)}.withVariations()
    }
    private fun ruleFor(from:List<String>) = rules.first { from == it.from}

    data class Pattern(val from: List<String>, val to: List<String>) {
        companion object {
            fun parse(f: String, t:String):Pattern = Pattern(f.split("/"), t.split("/"))
        }

        fun withVariations(): List<Pattern> =
            (0..3).fold(listOf(this.from)) { acc, i ->
                val curr = acc.last()
                acc + listOf(flip(curr), rotate(curr))
            }.distinct().map {
                Pattern(it, to)
            }

        private fun rotate(pattern: List<String>): List<String> {
            val size = pattern.size
            return (0 until size).map { row ->
                (0 until size).map { col ->
                    pattern[size - 1 - col][row]
                }.joinToString("")
            }
        }

        private fun flip(pattern: List<String>): List<String> =  pattern.map { it.reversed() }
    }

    fun puzzle1() { solve(5).printAnswer() }
    fun puzzle2() { solve(18).printAnswer() }

    private val startPattern = listOf(
        ".#.",
        "..#",
        "###")

    fun solve(iterations: Int): Int =
        (1..iterations).fold(startPattern) { grid, _ -> enhance(grid) }
            .sumOf { r -> r.count { it =='#' } }

    private fun enhance(grid: List<String>): List<String> {
        val size = grid.size
        val blockSize = if (size % 2 == 0) 2 else 3
        val newBlockSize = blockSize + 1
        val blocksPerSide = size / blockSize
        val newSize = blocksPerSide * newBlockSize

        val newGrid = Array(newSize) { CharArray(newSize) { '.' } }

        for (blockRow in 0 until blocksPerSide) {
            for (blockCol in 0 until blocksPerSide) {
                val block = extractBlock(grid, blockRow, blockCol, blockSize)
                val enhancedBlock = ruleFor(block)
                placeBlock(newGrid, enhancedBlock.to, blockRow, blockCol, newBlockSize)
            }
        }

        return newGrid.map { it.joinToString("") }
    }

    private fun extractBlock(grid: List<String>, blockRow: Int, blockCol: Int, blockSize: Int): List<String> {
        val startRow = blockRow * blockSize
        val startCol = blockCol * blockSize

        return (0 until blockSize).map { y ->
            (0 until blockSize).map { x ->
                grid[startRow + y][startCol + x]
            }.joinToString("")
        }
    }

    private fun placeBlock(grid: Array<CharArray>, block: List<String>, blockRow: Int, blockCol: Int, blockSize: Int) {
        val startRow = blockRow * blockSize
        val startCol = blockCol * blockSize

        block.forEachIndexed { y, line -> line.forEachIndexed { x, c ->
            grid[startRow + y][startCol + x] = c
        } }
    }
}