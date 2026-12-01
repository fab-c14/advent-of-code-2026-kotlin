import sys
from collections import Counter
from math import prod


def solve(path):
    with open(path) as f:
        ids = [int(line) for line in f if line.strip()]

    counts = Counter(ids)
    by_freq = sorted(counts.items(), key=lambda item: item[1])

    part1 = prod(id_ for id_, _ in by_freq[-3:])  # three most common
    part2 = prod(id_ for id_, _ in by_freq[:3])   # three least common
    return part1, part2


if __name__ == "__main__":
    path = sys.argv[1] if len(sys.argv) > 1 else "input.txt"
    p1, p2 = solve(path)
    print("Part 1:", p1)
    print("Part 2:", p2)
