import java.io.File

const val ORDER = "roygbv"

// Distance from color index `pos` to the next waypoint of color `target`
fun dist(pos: Int, target: Int): Int {
    val d = Math.floorMod(target - pos, 6)
    return if (d == 0) 6 else d // same color means a full lap
}

fun travel(program: String): Long {
    var pos = 0 // start on red
    var total = 0L
    for (ch in program.trim()) {
        val target = ORDER.indexOf(ch)
        total += dist(pos, target)
        pos = target
    }
    return total
}

fun greedy(program: String): Long {
    val left = IntArray(6)
    for (ch in program.trim()) left[ORDER.indexOf(ch)]++

    var pos = 0
    var total = 0L
    repeat(left.sum()) {
        // pick the remaining color that sends the robot furthest
        val target = (0 until 6).filter { left[it] > 0 }.maxBy { dist(pos, it) }
        left[target]--
        total += dist(pos, target)
        pos = target
    }
    return total
}

fun main(args: Array<String>) {
    val path = args.firstOrNull() ?: "input.txt"
    val program = File(path).readText()
    println("Part 1: ${travel(program)}")
    println("Part 2: ${greedy(program)}")
}
