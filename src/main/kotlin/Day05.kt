import java.io.File

fun main() {
    Day05().puzzle1()
    Day05().puzzle2()
}

class Day05 {
    private val file = File("inputs/day05.txt")

    fun puzzle1() {
        //val nums = mutableListOf(0, 3, 0, 1, -3)
        val nums = file.readLines().map { it.toInt() }.toMutableList()
        var steps = 0
        var pointer = 0
        while (true) {
            if (pointer !in nums.indices) break

            val nxt = nums[pointer]
            nums[pointer]++
            steps++
            pointer += nxt
        }

        steps.printAnswer()
    }

    fun puzzle2() {
        //val nums = mutableListOf(0, 3, 0, 1, -3)
        val nums = file.readLines().map { it.toInt() }.toMutableList()
        var steps = 0
        var pointer = 0
        while (true) {
            if (pointer !in nums.indices) break

            val nxt = nums[pointer]
            if (nxt>=3) nums[pointer]-- else nums[pointer]++
            steps++
            pointer += nxt
        }

        steps.printAnswer()

    }
}