import java.io.File

fun main() {
    Day07().puzzle1()
    Day07().puzzle2()
}

class Day07 {
    private val file = File("inputs/day07.txt")

    fun puzzle1() {
        file.readLines().fold(Pair(emptyList<String>(), emptyList<String>())) { (nodes, connections), line ->
            val parts = line.split(" -> ")
            val node = parts[0].substringBefore(" (")
            val nodeConnections = if (parts.size == 1) emptyList() else parts[1].trim().split(", ")
            nodes + node  to connections + nodeConnections
        }.let { (allNodes, allConnections) ->
            allNodes.first { it !in allConnections }.printAnswer()
        }
    }

    fun puzzle2() {
        class Node(val name:String, val weight:Int, val conns:List<String>)

        // use regex to extract class
        val regex = Regex("""^(\w+)\s*\((\d+)\)(?:\s*->\s*(.+))?$""")
        val nodes = file.readLines().mapNotNull {
            regex.matchEntire(it)?.let {
                Node(it.groupValues[1], it.groupValues[2].toInt(), it.groupValues[3].takeIf { it.isNotBlank() }?.split(", ") ?: emptyList())
            }
        }
        val nodemap = nodes.associateBy { it.name }


        val weightCache = HashMap<String, Int>()
        fun findStackWeight(name: String): Int {
            val node = nodemap[name]!!
            return weightCache.getOrPut(name) {
                if (node.conns.isEmpty()) node.weight
                else node.weight + node.conns.sumOf { findStackWeight(it) }
            }
        }


        fun findUnbalanced(name: String): Int? {
            val node = nodemap[name]!!
            if (node.conns.isEmpty()) return null

            val groups = node.conns.map { it to findStackWeight(it) }.groupBy { it.second }
            if (groups.size == 1) return null // is already balanced

            // Find which weight appears only once (the unbalanced one)
            val unbalancedGroup = groups.entries.find { it.value.size == 1 }
            val balancedGroup = groups.entries.find { it.value.size > 1 }

            if (unbalancedGroup != null && balancedGroup != null) {
                val unbalancedChild = unbalancedGroup.value[0].first
                val unbalancedWeight = unbalancedGroup.key
                val correctWeight = balancedGroup.key

                // First, check if the unbalanced child itself has unbalanced children
                val deeperUnbalanced = findUnbalanced(unbalancedChild)
                if (deeperUnbalanced != null) {
                    return deeperUnbalanced
                }

                // If not, this child is the one that needs fixing
                val difference = correctWeight - unbalancedWeight
                return nodemap[unbalancedChild]!!.weight + difference
            }
            return null
        }

        findUnbalanced("xegshds")?.printAnswer() // answer from p1
    }
}