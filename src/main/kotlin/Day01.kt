import java.io.File

fun main() {
    Day01().puzzle1()
    Day01().puzzle2()
}

class Day01 {
    private val file = File("inputs/day01.txt")

    fun puzzle1(input: String = file.readText()) {
//        input.map{ it.digitToInt() }.let { ints ->
//            ints.windowed(2, 1, true) {
//                val (a,b) = if (it.size == 2) it else listOf(it[0], ints[0])
//                if (a == b) a else 0
//            }.sum().printAnswer()
//        }

        (input+input.first()).map { it.digitToInt() }.windowed(2, 1) { (a, b) -> if (a == b) a else 0 }.sum().printAnswer()
    }

    fun puzzle2(input: String = file.readText()) {
        input.map { it.digitToInt() }.let { nums ->
            nums.indices.sumOf { if (nums[it] == nums[(it + nums.size / 2) % nums.size]) nums[it] else 0 }.printAnswer()
        }
    }
}