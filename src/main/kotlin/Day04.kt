import java.io.File

fun main() {
    Day04().puzzle1()
    Day04().puzzle2()
}

class Day04 {
    private val file = File("inputs/day04.txt")

    private fun List<String>.validPass() = this.groupingBy { it }.eachCount().all { (_, count) -> count == 1 }
    private fun String.orderChars() = this.toList().sorted().joinToString("")

    fun puzzle1() = file.readLines().count { it.split(" ").validPass() }.printAnswer()
    fun puzzle2() = file.readLines().count { it.split(" ").map { it.orderChars() }.validPass() }.printAnswer()
}