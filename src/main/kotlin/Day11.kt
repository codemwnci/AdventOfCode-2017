import java.io.File
import kotlin.math.abs

fun main() {
    Day11().puzzle1()
    Day11().puzzle2()
}

class Day11 {
    private val file = File("inputs/day11.txt")

    data class HexPos(val x: Int, val y: Int, val z: Int) {
        fun distanceFromOrigin(): Int = (abs(x) + abs(y) + abs(z)) / 2
        fun move(direction: String): HexPos {
            return when (direction.lowercase()) {
                "n"  -> HexPos(x, y + 1, z - 1)
                "ne" -> HexPos(x + 1, y, z - 1)
                "se" -> HexPos(x + 1, y - 1, z)
                "s"  -> HexPos(x, y - 1, z + 1)
                "sw" -> HexPos(x - 1, y, z + 1)
                "nw" -> HexPos(x - 1, y + 1, z)
                else -> throw IllegalArgumentException("Invalid direction: $direction")
            }
        }
    }

    fun puzzle1() {
        var max = 0
        val final = file.readText().trim().split(",").fold(HexPos(0,0,0)) { pos, dir ->
            val newPos = pos.move(dir)
            max = maxOf(max, newPos.distanceFromOrigin())
            newPos
        }

        final.distanceFromOrigin().printAnswer("Part 1")
        max.printAnswer("Part 2")
    }

    fun puzzle2() {

    }
}