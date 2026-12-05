import re
import sys


def parse(text):
    return re.findall(r"\[([^\]]+)\]", text)


def press(value, button):
    s = str(value)
    if button == "oct":
        return int(oct(value)[2:])
    if button == "bksp":
        return int(s[:-1]) if len(s) > 1 else 0
    if button.startswith("*"):
        return value * int(button[1:])
    if button.startswith("/"):
        return value // int(button[1:])
    if "->" in button:
        a, b = button.split("->")
        return int(s.replace(a, b))
    # plain number: append its digits (replacing a lone 0)
    return int(button) if value == 0 else int(s + button)


def reachable(buttons, presses=3):
    seen = {0}
    frontier = {0}
    for _ in range(presses):
        frontier = {press(v, b) for v in frontier for b in buttons}
        seen |= frontier
    return seen


def reachable_capped(buttons, limit=9999):
    # screen holds at most four digits; a press that would go past that does nothing
    seen = {0}
    stack = [0]
    while stack:
        v = stack.pop()
        for b in buttons:
            nxt = press(v, b)
            if nxt <= limit and nxt not in seen:
                seen.add(nxt)
                stack.append(nxt)
    return seen


if __name__ == "__main__":
    path = sys.argv[1] if len(sys.argv) > 1 else "input.txt"
    buttons = parse(open(path).read())
    print("Part 1:", sum(reachable(buttons)))
    print("Part 2:", sum(reachable_capped(buttons)))