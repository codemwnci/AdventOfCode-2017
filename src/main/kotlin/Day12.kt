import java.io.File

fun main() {
    Day12().puzzle1()
    Day12().puzzle2()
}

class Day12 {
    private val file = File("inputs/day12.txt")

    private fun findConnections(list: Map<Int, List<Int>>, start: Int): Set<Int> {
        val visited = mutableSetOf<Int>()
        val queue = mutableListOf(start)

        while (queue.isNotEmpty()) {
            val current = queue.removeAt(0)
            if (current in visited) continue

            visited.add(current)
            list[current]?.forEach { conn ->
                if (conn !in visited) queue.add(conn)
            }
        }
        return visited
    }

    fun puzzle1() {
        val list = file.readLines().associate {
            it.substringBefore(" <").toInt() to
            it.substringAfter("> ").split(", ").map { it.toInt() }
        }
        findConnections(list, 0).size.printAnswer()
    }

    fun puzzle2() {
        val list = file.readLines().associate {
            it.substringBefore(" <").toInt() to
                    it.substringAfter("> ").split(", ").map { it.toInt() }
        }

        val pipes = list.keys.toMutableSet()
        var groupCount = 0

        while (pipes.isNotEmpty()) {
            // Pick any remaining program and find its entire connected component
            val start = pipes.first()
            val component = findConnections(list, start)

            // Remove all programs in this component from our remaining set
            pipes.removeAll(component)
            groupCount++
        }
        groupCount.printAnswer()
    }
}