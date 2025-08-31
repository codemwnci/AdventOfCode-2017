import java.io.File

fun main() {
    Day24().puzzle1()
    Day24().puzzle2()
}

class Day24 {
    private val file = File("inputs/day24.txt")
    private val parts = file.readLines().map { it.split("/").let { (a, b) -> BridgePart(a.toInt(), b.toInt()) } }
    data class BridgePart(val a:Int, val b:Int) {
        fun strength() = a+b
        fun hasPort(port:Int) = a == port || b == port
        fun otherPort(port:Int) = if (a == port) b else a
    }

    fun puzzle1() {
        constructBridges(parts).maxOf { bridge -> bridge.sumOf { it.strength() } }.printAnswer()
    }

    fun puzzle2() {
        val bridges = constructBridges(parts)
        val longest = bridges.maxOf { it.size }
        bridges.filter { it.size == longest }.maxOf { bridge -> bridge.sumOf { it.strength() } }.printAnswer()
    }

    private fun constructBridges(parts: List<BridgePart>, used: Set<BridgePart> = emptySet(), currentPort: Int = 0, currentBridge: List<BridgePart> = emptyList()): List<List<BridgePart>> {
        val bridges = mutableListOf<List<BridgePart>>()
        bridges.add(currentBridge)

        // Try to extend the bridge
        parts.forEach { part ->
            if (part !in used && part.hasPort(currentPort)) {
                bridges.addAll(constructBridges(parts, used + part, part.otherPort(currentPort), currentBridge + part))
            }
        }
        return bridges
    }
}