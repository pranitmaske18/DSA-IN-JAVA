
from collections import deque

# Generate all possible next states
def get_successors(state):

    successors = []
    stacks = [list(s) for s in state]

    for i in range(len(stacks)):

        if not stacks[i]:
            continue

        # Get top block
        block = stacks[i][-1]

        # Move block to another stack
        for j in range(len(stacks)):

            if i == j:
                continue

            new_stacks = [s[:] for s in stacks]

            new_stacks[i].pop()
            new_stacks[j].append(block)

            new_state = tuple(
                tuple(s) for s in new_stacks if s
            )

            successors.append(new_state)

        # Move block to table
        new_stacks = [s[:] for s in stacks]

        new_stacks[i].pop()
        new_stacks.append([block])

        new_state = tuple(
            tuple(s) for s in new_stacks if s
        )

        successors.append(new_state)

    return successors


# Breadth First Search
def bfs(start, goal):

    queue = deque([(start, [start])])
    visited = {start}

    while queue:

        current, path = queue.popleft()

        # Check goal state
        if current == goal:
            return path

        # Generate next states
        for nxt in get_successors(current):

            if nxt not in visited:

                visited.add(nxt)
                queue.append((nxt, path + [nxt]))

    return None


# Display state
def print_state(state):

    print("-------------------------")

    for i, stack in enumerate(state):
        print("Stack", i + 1, ":", list(stack))

    print("-------------------------")


# Main program

# Initial state: A on B on C
start = (('C', 'B', 'A'),)

# Goal state: C on B on A
goal = (('A', 'B', 'C'),)

solution = bfs(start, goal)

if solution:

    print("\nSolution Found!\n")

    for step, state in enumerate(solution):

        print("Step", step)
        print_state(state)

    print("Total Moves:", len(solution) - 1)

else:
    print("No solution found")
