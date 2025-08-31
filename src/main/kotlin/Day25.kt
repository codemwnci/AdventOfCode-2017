import java.io.File

fun main() {
    Day25().puzzle1()
}

class Day25 {
    private val file = File("inputs/day25.txt")
    data class StateLogic(val ifVal: Int, val writeVal: Int, val moveCursorDir: String, val continueTo: String)

    fun puzzle1() {
        val inp = file.readLines()

        val firstState = inp.first().dropLast(1).takeLast(1)
        val steps = inp.drop(1).first().substringAfter("Perform a diagnostic checksum after ").substringBefore(" steps.").toInt()

        val states = inp.drop(3).splitOnBlank().map {
            Pair(it[0].dropLast(1).takeLast(1),
                it.drop(1).chunked(4).map {
                    StateLogic(
                        it[0].dropLast(1).takeLast(1).toInt(),
                        it[1].dropLast(1).takeLast(1).toInt(),
                        it[2].dropLast(1).takeLast(5).trim(),
                        it[3].dropLast(1).takeLast(1)
                    )
                }
            )
        }.toMap()

        var cursor = 0
        val onSwitches = mutableSetOf<Int>()

        var currentState = firstState
        repeat(steps) {
            val state = states[currentState]
            val currVal = if (cursor in onSwitches) 1 else 0
            val logic = state!!.first { it.ifVal == currVal }

            if (logic.writeVal == 1) onSwitches.add(cursor) else onSwitches.remove(cursor)
            cursor += if (logic.moveCursorDir == "right") 1 else -1
            currentState = logic.continueTo
        }

        onSwitches.size.printAnswer()
    }
}