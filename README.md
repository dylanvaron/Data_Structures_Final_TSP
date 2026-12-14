# Traveling Salesperson — Advanced CS Semester Project

### Student Names: Daniel Rudnik & Dylan Varon
#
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

      Our singly linked list is made up of individual objects called ListNodes. ListNodes store two things, a Point object containing its X and Y coordinates, and a reference to the next ListNode in the list. The first ListNode represents the tour's starting location, that ListNode points to the next ListNode which represents the next location on the tour, which then points to another location until you reach the end. However, the final LinkNode references null instead of the starting location. This is done because having last reference first as the next location would result in a traversal looping forever since the code doesn't know when to end. By having the last node reference null, the code knows exactly when to stop. We deal with return-to-start by having our distance and insertion methods account for those after traversing the linked list.
- Explain **insertNearest** in your own words, including the tie rule.

      When inserting a new node with insertNearest, you traverse through the existing tour to find the node closest to the new node. We made a helper method named calcDistance() that took in two nodes and returned a double representing their distance. After finding the node in the tour closest to the new node, it inserts the new node directly after the closest node. If there are two points in the tour that are equally close to the new node, whichever one comes earlier in the tour is where the new node is inserted.
- State the time complexity of one insertion and constructing an N-point tour.

      A single insertion has a Big O of O(n). This is because you traverse through your entire list to find the closest node. Constructing an N-point tour has a Big O of O(n²), since you have to do the O(n) insertion n amount of times.

## Tests and results

Fill in at least three tests, including an edge case.

| File / case | Expected behavior | Your observed result |
| --- | --- | --- |
| `tsp5.txt` | Nearest route length ~577.79 | 577.9 |
| `empty.txt` | 0 points, 0 distance | 0.0 |
| `one.txt` | 1 point, 0 distance | 0.0 |
| `tie.txt` | 3 points, 4 distance | 4.0 |
| `data/duplicate_points.txt` | 5 points, ~212.11 distance | 5 points, 212.11 distance |
| Tail-Pointer regression | 4 points, order: (`(20,20)`,`(40,20)`,`(41,20)`,`(80,20)`) | 4 points, order: (`(20,20)`,`(40,20)`,`(41,20)`,`(80,20)`) |

## Extension (5 points)

Extension selected: [`insertSmallest()`]

For our extension we chose to implement the insert smallest algorithm. This involved making an `insertSmallest()` method in `Tour.java`. `insertSmallest()` is very similar to `insertNearest()` in that they both take in a Point object, and then use an algorithm to determine where to insert it in the tour. The difference is that where `insertNearest()` finds the node in the tour closest to the new node, `insertSmallest()` finds the location in the tour that would add the least distance. It does this by looping through every edge in the tour, finding what the distance would be if the new node were inserted there, and finding the edge where insertion would add the least distance to the tour.

## Partner contributions

**Dylan**: `insertSmallest()`, documentation, prettifying `draw()`.

**Daniel**: `size()`, `add()`, `print()`, `draw()`.

**Both**: Constructor, `distance`, `calcDistance()` (distance helper method), `insertNearest()`.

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

    Both edge cases are in the Tests and Results section.
