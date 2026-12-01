import java.io.File

fun main(args: Array<String>) {
    val path = args.firstOrNull() ?: "input.txt"
    val ids = File(path).readLines()
        .filter { it.isNotBlank() }
        .map { it.trim().toLong() }

    // Count how often each ID appears, then sort IDs by that count
    val byFreq = ids.groupingBy { it }.eachCount()
        .entries
        .sortedBy { it.value }
        .map { it.key }

    val part1 = byFreq.takeLast(3).reduce(Long::times) // three most common
    val part2 = byFreq.take(3).reduce(Long::times)     // three least common

    println("Part 1: $part1")
    println("Part 2: $part2")
}
