# Traveling Salesperson — Advanced CS Semester Project

Names: Daniel Rudnik, Dylan Varon
For this project, our goal was that given a set of coordinates, we needed to create an algorithm to traverse through them in the least amount of distance. We did this via our custom node and linked list for our project to make sure that the distance was accurate without our linked list looping. We did a distance calculation from the end to the start in a straight line so that our linked list would not loop. InsertNearest works by calculating the distance from the added node to every node around it and comparing them to find the least distance from a current node and then adding it to the closest point. The time complexity of 


Contributions:
Dylan:
Wrote insertSmallest, insertNearest, distanceHelper, documentation, and print
Danny:
Starter methods like draw, making the node, size, add, print, distance, and part of insertNearest
Although we both worked together in call and in person very closely on the project.
## Run instructions

Open a terminal in the project folder:

```sh
javac *.java
java TSPClientDriver data/tsp5.txt nearest
java TSPClientDriver data/tsp100.txt nearest
```

`java TSPClientDriver` uses `data/tsp5.txt nearest` by default. The driver
also accepts `append`. Mode `smallest` is only for students who implement the
optional `insertSmallest` extension. The graphic viewer requires a desktop;
numeric output also works when there is no display.

## Implementation and data structures

- Explain how your custom **singly linked list** represents a tour, including
  why the final `next` is null despite the return-to-start edge.
- Explain **insertNearest** in your own words, including the tie rule.
- State the time complexity of one insertion and constructing an N-point tour.

## Tests and results

Fill in at least three tests, including an edge case.

| File / case | Expected behavior | Your observed result |
| --- | --- | --- |
| `tsp5.txt` | Nearest route length ~577.79 | |
| `empty.txt` | 0 points, 0 distance | |
| `one.txt` | 1 point, 0 distance | |
| Your additional case | | |

## Extension (5 points)

Extension selected: [describe]

Explain what new algorithm or feature you implemented and how you tested it.
Mention any extra Java files you created or modified.

## Partner contributions

If working with a partner, describe what each student contributed. Both
students must understand the whole project.

## Sources and integrity

List all permitted external resources consulted. This project adapts the
Traveling Salesperson heuristic assignment of Robert Sedgewick and Kevin
Wayne (Princeton University), subsequently adapted by Baker Franke.

All non-starter code must be your own. AI-generated code and previously
completed projects are not permitted.

### Extra linked-list checks

- `data/duplicate_points.txt` contains five Point objects, including two with
  identical coordinates. Both must still appear as separate linked-list nodes.
- Tail-pointer regression: start a `Tour`, call `add` for `(20,20)` and
  `(40,20)`, then `insertNearest` for `(41,20)`, then `add` for `(80,20)`.
  `size()` and `print()` must both show four nodes, in that order.
  A stale `last` pointer may silently disconnect a node.

Document the observed results of both checks in your testing notes.
