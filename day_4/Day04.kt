import java.io.File

// Every position with the same index mod p must agree on its known color
fun fits(code: String, p: Int): Boolean {
    val seen = CharArray(p) { '?' }
    for (i in code.indices) {
        val ch = code[i]
        if (ch == '?') continue
        val slot = i % p
        if (seen[slot] == '?') seen[slot] = ch
        else if (seen[slot] != ch) return false
    }
    return true
}

fun minInstructions(code: String): Int =
    (1..code.length).first { fits(code, it) }

fun main(args: Array<String>) {
    val path = args.firstOrNull() ?: "input.txt"
    val codes = File(path).readLines().map { it.trim() }.filter { it.isNotEmpty() }
    println("Part 1: ${codes.sumOf { minInstructions(it) }}")
    println("Part 2: ${minInstructions(codes.joinToString(""))}")
}