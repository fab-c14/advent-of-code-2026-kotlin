import java.io.File

fun parseGrid(text: String) = text.lines().map { it.trim() }.filter { it.isNotEmpty() }

fun countSquares(grid: List<String>): Long {
    val rows = grid.size
    fun isTree(r: Int, c: Int) = r < rows && c < grid[r].length && grid[r][c] == '#'

    var total = 0L
    for (r in grid.indices) {
        val cols = grid[r].indices.filter { grid[r][it] == '#' }
        // every pair of trees in a row is a possible top edge
        for (i in cols.indices) {
            for (j in i + 1 until cols.size) {
                val c1 = cols[i]
                val c2 = cols[j]
                val d = c2 - c1
                if (isTree(r + d, c1) && isTree(r + d, c2)) total++
            }
        }
    }
    return total
}

fun countRotated(grid: List<String>): Long {
    val trees = grid.indices.flatMap { r ->
        grid[r].indices.filter { grid[r][it] == '#' }.map { c -> r to c }
    }
    val treeSet = trees.toHashSet()

    var total = 0L
    for ((pr, pc) in trees) {
        for ((qr, qc) in trees) {
            val dr = qr - pr
            val dc = qc - pc
            // Of a square's four edge directions exactly one has dc > 0 and dr >= 0,
            // so only using that one counts every square once.
            if (dc <= 0 || dr < 0) continue
            // rotate the edge 90 degrees to get the other two corners
            if ((pr + dc to pc - dr) in treeSet && (qr + dc to qc - dr) in treeSet) total++
        }
    }
    return total
}

fun main(args: Array<String>) {
    val path = args.firstOrNull() ?: "input.txt"
    val grid = parseGrid(File(path).readText())
    println("Part 1: ${countSquares(grid)}")
    println("Part 2: ${countRotated(grid)}")
}
