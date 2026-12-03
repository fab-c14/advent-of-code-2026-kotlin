import sys


def parse(text):
    grid = [line.strip() for line in text.splitlines() if line.strip()]
    trees = [(r, c) for r, line in enumerate(grid) for c, ch in enumerate(line) if ch == "#"]
    return grid, trees


def count_squares(text):
    grid, trees = parse(text)
    tree_set = set(trees)
    rows = len(grid)
    total = 0
    for r, line in enumerate(grid):
        cols = [c for c, ch in enumerate(line) if ch == "#"]
        # every pair of trees in a row is a possible top edge
        for i, c1 in enumerate(cols):
            for c2 in cols[i + 1:]:
                d = c2 - c1
                if r + d < rows and (r + d, c1) in tree_set and (r + d, c2) in tree_set:
                    total += 1
    return total


def count_rotated(text):
    _, trees = parse(text)
    tree_set = set(trees)
    total = 0
    for p in trees:
        for q in trees:
            dr, dc = q[0] - p[0], q[1] - p[1]
            # Of a square's four edge directions exactly one has dc > 0 and dr >= 0,
            # so only using that one counts every square once.
            if dc <= 0 or dr < 0:
                continue
            # rotate the edge 90 degrees to get the other two corners
            if (p[0] + dc, p[1] - dr) in tree_set and (q[0] + dc, q[1] - dr) in tree_set:
                total += 1
    return total


if __name__ == "__main__":
    path = sys.argv[1] if len(sys.argv) > 1 else "input.txt"
    text = open(path).read()
    print("Part 1:", count_squares(text))
    print("Part 2:", count_rotated(text))
