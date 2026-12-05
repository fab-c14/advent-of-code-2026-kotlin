import java.io.File
import java.math.BigInteger

fun parseButtons(text: String): List<String> =
    Regex("""\[([^\]]+)\]""").findAll(text).map { it.groupValues[1] }.toList()

// BigInteger so long chains of appends and multiplies in Part 2 can't overflow
fun press(value: BigInteger, button: String): BigInteger {
    val s = value.toString()
    return when {
        button == "oct" -> BigInteger(value.toString(8))
        button == "bksp" -> if (s.length > 1) BigInteger(s.dropLast(1)) else BigInteger.ZERO
        button.startsWith("*") -> value * BigInteger(button.drop(1))
        button.startsWith("/") -> value / BigInteger(button.drop(1))
        "->" in button -> {
            val (a, b) = button.split("->")
            BigInteger(s.replace(a, b))
        }
        // plain number: append its digits (replacing a lone 0)
        else -> if (value.signum() == 0) BigInteger(button) else BigInteger(s + button)
    }
}

fun reachable(buttons: List<String>, presses: Int = 3): Set<BigInteger> {
    val seen = mutableSetOf(BigInteger.ZERO)
    var frontier = setOf(BigInteger.ZERO)
    repeat(presses) {
        frontier = frontier.flatMap { v -> buttons.map { press(v, it) } }.toSet()
        seen += frontier
    }
    return seen
}

// Screen holds at most four digits; a press that would go past that does nothing
fun reachableCapped(buttons: List<String>, limit: BigInteger = BigInteger.valueOf(9999)): Set<BigInteger> {
    val seen = mutableSetOf(BigInteger.ZERO)
    val stack = ArrayDeque(listOf(BigInteger.ZERO))
    while (stack.isNotEmpty()) {
        val v = stack.removeLast()
        for (b in buttons) {
            val next = press(v, b)
            if (next <= limit && seen.add(next)) stack.addLast(next)
        }
    }
    return seen
}

fun main(args: Array<String>) {
    val path = args.firstOrNull() ?: "input.txt"
    val buttons = parseButtons(File(path).readText())
    println("Part 1: ${reachable(buttons).fold(BigInteger.ZERO, BigInteger::add)}")
    println("Part 2: ${reachableCapped(buttons).fold(BigInteger.ZERO, BigInteger::add)}")
}