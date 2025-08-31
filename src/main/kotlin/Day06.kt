import java.io.File

fun main() {
    Day06().puzzle1()
    Day06().puzzle2()
}

class Day06 {
    private val file = File("inputs/day06.txt")

    fun puzzle1(input:String = file.readText().trim()) {
        val buckets = input.split(" ", "\t").map { it.toInt() }

        tailrec fun findStep(step: Int, buckets: List<Int>, previous: Set<List<Int>> = emptySet()): Int {
            if (previous.contains(buckets)) return step

            val maxIndex = buckets.indexOf(buckets.max())
            val spread = buckets.max() / buckets.size
            val remIdx = (1 .. (buckets.max() % buckets.size)).map { num -> (maxIndex + num) % buckets.size }

            return findStep(step+1,
                buckets.mapIndexed { idx, bucket ->
                    (if (idx == maxIndex) 0 else bucket) + spread + (if (idx in remIdx) 1 else 0)
                },
                previous+listOf(buckets)
            )
        }

        findStep(0, buckets).printAnswer()

    }

    fun puzzle2(input:String = file.readText().trim()) {
        val buckets = input.split(" ", "\t").map { it.toInt() }

        tailrec fun findStepDiff(step: Int, buckets: List<Int>, previous: List<List<Int>> = emptyList()): Int {
            if (previous.contains(buckets)) return step - previous.indexOf(buckets)

            val maxIndex = buckets.indexOf(buckets.max())
            val spread = buckets.max() / buckets.size
            val remIdx = (1 .. (buckets.max() % buckets.size)).map { num -> (maxIndex + num) % buckets.size }

            return findStepDiff(step+1,
                buckets.mapIndexed { idx, bucket ->
                    (if (idx == maxIndex) 0 else bucket) + spread + (if (idx in remIdx) 1 else 0)
                },
                previous+listOf(buckets)
            )
        }

        findStepDiff(0, buckets).printAnswer()
    }
}