import java.io.File

fun main() {
    Day02().puzzle1()
    Day02().puzzle2()
}

class Day02 {
    private val file = File("inputs/day02.txt")

    fun puzzle1() {
        file.readLines().map {
            it.split("\t", " ").map { it.toInt() }.let { it.max() - it.min() }
        }.sum().printAnswer()
    }

    fun puzzle2() {
        file.readLines().map { it.split("\t", " ").map { it.toInt() }.let {
            // return the division of the only two divisible numbers by - finding all combintations of 2, find first (only) where the
            // larger number is wholly divisible by the smaller number....then return the division
            it.combinations(2).first { it.max() % it.min() == 0 }.let { it.max()/it.min() }
        } }.sum().printAnswer()
    }
}