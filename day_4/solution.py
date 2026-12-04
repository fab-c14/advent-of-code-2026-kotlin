import sys


def fits(code, p):
    # every position with the same index mod p must agree on its known color
    seen = [None] * p
    for i, ch in enumerate(code):
        if ch == "?":
            continue
        slot = i % p
        if seen[slot] is None:
            seen[slot] = ch
        elif seen[slot] != ch:
            return False
    return True


def min_instructions(code):
    return next(p for p in range(1, len(code) + 1) if fits(code, p))


if __name__ == "__main__":
    path = sys.argv[1] if len(sys.argv) > 1 else "input.txt"
    codes = [line.strip() for line in open(path) if line.strip()]
    print("Part 1:", sum(min_instructions(c) for c in codes))
    print("Part 2:", min_instructions("".join(codes)))