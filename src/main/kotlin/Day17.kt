import java.io.File

fun main() {
    Day17().puzzle1()
    Day17().puzzle2()
}

class Day17 {
    private val file = File("inputs/day17.txt")
    private val steps = file.readText().trim().toInt()
    //val steps = 3

    fun puzzle1() {
        val buffer = mutableListOf(0)
        var pos = 0
        (1..2017).forEach{
            pos = (pos + steps) % buffer.size
            buffer.add(pos + 1, it)
            pos = pos + 1
        }
        buffer[buffer.indexOf(2017)+1].printAnswer()

    }

    fun puzzle2() {
        var pos = 0
        var bufferSize = 1 // starts with just [0]
        var valueAfterZero = -1

        repeat(50_000_000) { i ->
            pos = (pos + steps) % bufferSize

            // If we're inserting at position 1 (right after 0), this becomes our new "value after zero"
            if (pos == 0) valueAfterZero = i+1

            pos++
            bufferSize++
        }
        valueAfterZero.printAnswer()
    }
}