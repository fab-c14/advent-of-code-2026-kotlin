import java.io.File

/** Reads day_N/input.txt (or another file name) as lines. */
fun readInput(day: Int, name: String = "input.txt"): List<String> =
    File("day_$day/$name").readLines()

/** Prints a value with a label and returns it. */
fun <T> T.println(label: String = ""): T = also { kotlin.io.println(if (label.isEmpty()) "$it" else "$label: $it") }
