import java.io.File
import kotlin.math.abs
import kotlin.math.ceil
import kotlin.math.sqrt

fun main() {
    Day03().puzzle1()
    Day03().puzzle2()
}

class Day03 {
    private val file = File("inputs/day03.txt")

    fun puzzle1(pos: Int = file.readLines().first().toInt()) {
        val (x, y) = getCoordinates(pos)
        (abs(x) + abs(y)).printAnswer()
    }

    private fun getCoordinates(n: Int): Pair<Int, Int> {
        if (n == 1) return Pair(0, 0)

        val ring = ceil((sqrt(n.toDouble()) - 1) / 2).toInt()
        val sideLength = 2 * ring + 1
        val maxInRing = sideLength * sideLength
        val minInRing = (sideLength - 2) * (sideLength - 2) + 1

        val positionInRing = n - minInRing
        val sideIndex = positionInRing / (sideLength - 1)
        val positionOnSide = positionInRing % (sideLength - 1)

        return when (sideIndex) {
            0 -> Pair(ring, -ring + 1 + positionOnSide)  // Right side, going up
            1 -> Pair(ring - 1 - positionOnSide, ring)   // Top side, going left
            2 -> Pair(-ring, ring - 1 - positionOnSide)  // Left side, going down
            else -> Pair(-ring + 1 + positionOnSide, -ring) // Bottom side, going right
        }
    }


    fun puzzle2(pos: Int = file.readLines().first().toInt()) {
        findFirstLargerValue(pos).printAnswer()
    }


    private fun findFirstLargerValue(target: Int): Int {
        // Map to store coordinate -> value
        val grid = mutableMapOf<Pair<Int, Int>, Int>()

        // Start at center with value 1
        var x = 0
        var y = 0
        grid[Pair(x, y)] = 1

        if (target < 1) return 1

        // Directions: right, up, left, down
        val directions = listOf(
            Pair(1, 0),   // right
            Pair(0, 1),   // up
            Pair(-1, 0),  // left
            Pair(0, -1)   // down
        )

        var currentDirection = 0
        var steps = 1

        while (true) {
            // Move in current direction for 'steps' number of steps
            repeat(2) { // Each step count is used twice (except the first)
                repeat(steps) {
                    // Move to next position
                    val dir = directions[currentDirection]
                    x += dir.first
                    y += dir.second

                    // Calculate sum of all adjacent squares
                    val sum = calculateAdjacentSum(grid, x, y)
                    grid[Pair(x, y)] = sum

                    if (sum > target) {
                        return sum
                    }
                }

                // Turn (change direction)
                currentDirection = (currentDirection + 1) % 4
            }

            // Increase step count after every full cycle
            steps++
        }
    }

    private fun calculateAdjacentSum(grid: Map<Pair<Int, Int>, Int>, x: Int, y: Int): Int {
        var sum = 0

        // Check all 8 adjacent positions (including diagonals)
        for (dx in -1..1) {
            for (dy in -1..1) {
                if (dx == 0 && dy == 0) continue // Skip current position

                val adjacent = Pair(x + dx, y + dy)
                sum += grid[adjacent] ?: 0
            }
        }

        return sum
    }
}