import java.io.File
import kotlin.math.max

fun main() {
    Day08().puzzle()
}

class Day08 {
    private val file = File("inputs/day08.txt")

    fun puzzle() {
        val regex = Regex("""^(\w+)\s(\w+)\s(-?\d+)\s\w+\s(\w+)\s(\W+)\s(-?\d+)${'$'}""")
        val registers = hashMapOf<String, Int>()

        fun evaluate(lhs:Int, expr:String, rhs: Int) = when(expr) {
            ">" -> lhs > rhs
            "<" -> lhs < rhs
            ">=" -> lhs >= rhs
            "==" -> lhs == rhs
            "<=" -> lhs <= rhs
            "!=" -> lhs != rhs
            else -> false
        }

        var maxvalue = 0

        file.readLines().forEach {
            regex.matchEntire(it)?.let {
                val rx = it.groupValues
                // 1 = register -- 2 = inc/dec -- 3 = amount ::: 4 = lhs, 5 = equality, 6 = rhs
                val lhs = registers.getOrDefault(rx[4], 0)
                if (evaluate(lhs, rx[5], rx[6].toInt())) {
                    val reg = registers.getOrDefault(rx[1], 0)
                    val amount = rx[3].toInt() * (if (rx[2]=="inc") 1 else -1)

                    registers[rx[1]] = reg+amount
                    maxvalue = max(maxvalue, reg+amount)
                }
            }
        }

        registers.maxOf { it.value }.printAnswer("Part 1")
        maxvalue.printAnswer("Part 2")

    }
}