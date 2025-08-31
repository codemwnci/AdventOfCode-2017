import java.io.File

fun main() {
    Day18().puzzle1()
    Day18().puzzle2()
}

class Day18 {
    private val file = File("inputs/day18.txt")

    fun puzzle1() {
        val reg = mutableMapOf<String, Long>()
        val instr = file.readLines().map { it.split(" ") }

        fun getValue(part: String) = if (part[0].isLetter()) reg.getOrDefault(part, 0L) else part.toLong()

        var sound = 0L
        var cursor = 0
        while (cursor in instr.indices) {
            val parts = instr[cursor]
            var inc = 1
            when (parts[0]) {
                "set" -> reg[parts[1]] = getValue(parts[2])
                "add" -> reg[parts[1]] = getValue(parts[1]) + getValue(parts[2])
                "mul" -> reg[parts[1]] = getValue(parts[1]) * getValue(parts[2])
                "mod" -> reg[parts[1]] = getValue(parts[1]) % getValue(parts[2])
                "snd" -> sound = getValue(parts[1])
                "jgz" -> if (getValue(parts[1]) > 0) inc = getValue(parts[2]).toInt()
                "rcv" -> if (getValue(parts[1]) > 0) break
            }
            cursor += inc
        }
        sound.printAnswer()
    }

    fun puzzle2() {
        class Processor(val instr: List<List<String>>, val send: ArrayDeque<Long>, val receive: ArrayDeque<Long>, val pId: Int) {
            val reg = mutableMapOf<String, Long>().apply { this["p"] = pId.toLong() }
            fun getValue(part: String) = if (part[0].isLetter()) reg.getOrDefault(part, 0L) else part.toLong()
            var cursor = 0
            var sendCount = 0

            fun canRun() = cursor in instr.indices && (instr[cursor][0] != "rcv" || receive.isNotEmpty())
            fun processNext() {
                val parts = instr[cursor]
                var inc = 1
                when (parts[0]) {
                    "set" -> reg[parts[1]] = getValue(parts[2])
                    "add" -> reg[parts[1]] = getValue(parts[1]) + getValue(parts[2])
                    "mul" -> reg[parts[1]] = getValue(parts[1]) * getValue(parts[2])
                    "mod" -> reg[parts[1]] = getValue(parts[1]) % getValue(parts[2])
                    "snd" -> {
                        send.addLast(getValue(parts[1]))
                        sendCount++
                    }
                    "jgz" -> if (getValue(parts[1]) > 0) inc = getValue(parts[2]).toInt()
                    "rcv" -> if (receive.isNotEmpty()) reg[parts[1]] = receive.removeFirst() else return
                }
                cursor += inc
            }
        }

        val instr = file.readLines().map { it.split(" ") }

        val p1Send = ArrayDeque<Long>()
        val p2Send = ArrayDeque<Long>()
        val p1 = Processor(instr, p1Send, p2Send, 0)
        val p2 = Processor(instr, p2Send, p1Send, 1)

        while (true) {
            val p1CanRun = p1.canRun()
            val p2CanRun = p2.canRun()

            if (!p1CanRun && !p2CanRun) break

            if (p1CanRun) p1.processNext()
            if (p2CanRun) p2.processNext()
        }

        p2.sendCount.printAnswer()
    }
}