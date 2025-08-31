import java.io.File

fun main() {
    Day23().puzzle1()
    Day23().puzzle2Optimized()
}

class Day23 {
    private val file = File("inputs/day23.txt")

    fun puzzle1() {
        val reg = mutableMapOf<String, Long>()
        val instr = file.readLines().map { it.split(" ") }

        fun getValue(part: String) = if (part[0].isLetter()) reg.getOrDefault(part, 0L) else part.toLong()

        var count = 0
        var cursor = 0
        while (cursor in instr.indices) {
            val parts = instr[cursor]
            var inc = 1
            when (parts[0]) {
                "set" -> reg[parts[1]] = getValue(parts[2])
                "sub" -> reg[parts[1]] = getValue(parts[1]) - getValue(parts[2])
                "mul" -> {
                    reg[parts[1]] = getValue(parts[1]) * getValue(parts[2])
                    count++
                }
                "jnz" -> if (getValue(parts[1]) != 0L) inc = getValue(parts[2]).toInt()
            }
            cursor += inc
        }
        count.printAnswer()
    }

//    fun puzzle2() {
//        val reg = mutableMapOf<String, Long>().apply { this.put("a", 1L) }
//        val instr = file.readLines().map { it.split(" ") }
//
//        fun getValue(part: String) = if (part[0].isLetter()) reg.getOrDefault(part, 0L) else part.toLong()
//
//        var count = 0
//        var cursor = 0
//        while (cursor in instr.indices) {
//            val parts = instr[cursor]
//            var inc = 1
//            when (parts[0]) {
//                "set" -> reg[parts[1]] = getValue(parts[2])
//                "sub" -> reg[parts[1]] = getValue(parts[1]) - getValue(parts[2])
//                "mul" -> {
//                    reg[parts[1]] = getValue(parts[1]) * getValue(parts[2])
//                    count++
//                }
//                "jnz" -> if (getValue(parts[1]) != 0L) inc = getValue(parts[2]).toInt()
//            }
//            cursor += inc
//        }
//        count.printAnswer()
//    }

    fun puzzle2Optimized() {
        val start = 108400L // b reg * 100 + 100000
        val end = 125400L // b + 17000
        val step = 17L

        var count = 0

        val numbers = mutableListOf<Long>()
        for (b in start..end step step) {
            numbers.add(b)
            if (!isPrime(b)) {
                count++
            }
        }
        count.printAnswer()
    }

    fun isPrime(n: Long): Boolean {
        if (n < 2) return false
        if (n == 2L) return true
        if (n % 2 == 0L) return false

        var i = 3L
        while (i * i <= n) {
            if (n % i == 0L) return false
            i += 2
        }
        return true
    }
}