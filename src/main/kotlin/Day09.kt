import java.io.File

fun main() {
    Day09().puzzle1()
    Day09().puzzle2()
}

class Day09 {
    private val file = File("inputs/day09.txt")

    fun puzzle1() {
        val removeCancelled = file.readText().trim().fold(emptyList<Char>() to false) { (list, isCancelled), c ->
            if (isCancelled) list to false
            else if (c == '!') list to true
            else list + c to false
        }.let { (chars, _) -> chars.joinToString("") }

        // now remove garbage (and commas)
        val removedGarbage = removeCancelled.fold(emptyList<Char>() to false) { (list, isGarbage), c ->
            if (isGarbage && c == '>') list to false
            else if (isGarbage && c != '>') list to true
            else if (!isGarbage && c == '<') list to true
            else list+c to false
        }.let { (chars, _) -> chars.joinToString("").replace(",", "") }

        val (score, _) = removedGarbage.fold(0 to 0) { (score, depth), c ->
            if (c == '{') score to depth+1
            else if (c == '}') score + depth to depth-1
            else score to depth // should never be reached after sanitising
        }

        score.printAnswer()
    }

    fun puzzle2() {
        val removeCancelled = file.readText().trim().fold(emptyList<Char>() to false) { (list, isCancelled), c ->
            if (isCancelled) list to false
            else if (c == '!') list to true
            else list + c to false
        }.let { (chars, _) -> chars.joinToString("") }

        val (score, _) = removeCancelled.fold(0 to false) { (score, isGarbage), c ->
            if (isGarbage && c == '>') score to false
            else if (isGarbage && c != '>') score+1 to true
            else if (!isGarbage && c == '<') score to true
            else score to false
        }

        score.printAnswer()
    }
}