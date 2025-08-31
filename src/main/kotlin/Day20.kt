import java.io.File
import kotlin.math.abs

fun main() {
    Day20().puzzle1()
    Day20().puzzle2()
}

class Day20 {
    private val file = File("inputs/day20.txt")
    data class XYZ(val x:Int, val y:Int, val z:Int) {
        fun manhattan() = abs(x) + abs(y) + abs(z)

        operator fun plus(other: XYZ) = XYZ(x + other.x, y + other.y, z + other.z)
        operator fun minus(other: XYZ) = XYZ(x - other.x, y - other.y, z - other.z)
        operator fun times(scalar: Int) = XYZ(x * scalar, y * scalar, z * scalar)
    }
    data class Particle(val idx:Int, val p: XYZ, val v: XYZ, val a: XYZ) {
        fun positionAt(t: Int): XYZ = p + v * t + (a * (t * (t + 1) / 2))
    }

    private val particles = file.readLines().mapIndexed { idx, str ->
        str.split(", ").map {
            it.drop(3).dropLast(1).split(",").map { it.toInt() }.let { (x,y,z) -> XYZ(x,y,z) }
        }.let { (p, v, a) ->
            Particle(idx, p, v, a)
        }
    }

    fun puzzle1() {
        val p = particles.minWith { p1, p2 ->
            compareValuesBy(p1, p2, { it.a.manhattan() }, { it.v.manhattan() }, { it.p.manhattan() })
        }
        p.idx.printAnswer()
    }

    // Needed lots of help from AI for part 2 - not sure I would have got this on my own
    fun puzzle2() {
        val remaining = particles.toMutableSet()

        // Simulate for enough steps to catch all collisions
        for (time in 0..50) {
            // Group particles by their position at this time
            val positionsMap = mutableMapOf<XYZ, MutableList<Particle>>()

            for (particle in remaining) {
                val pos = particle.positionAt(time)
                positionsMap.computeIfAbsent(pos) { mutableListOf() }.add(particle)
            }

            // Find all positions where multiple particles exist (collisions)
            val collidingParticles = mutableSetOf<Particle>()
            for ((_, particlesAtPos) in positionsMap) {
                if (particlesAtPos.size > 1) {
                    collidingParticles.addAll(particlesAtPos)
                }
            }

            remaining.removeAll(collidingParticles)
        }

        remaining.size.printAnswer()
    }
}