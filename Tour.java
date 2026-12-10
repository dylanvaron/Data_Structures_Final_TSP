import java.awt.Graphics;

/**
 * A tour stored as a CUSTOM singly linked list of Point objects.
 * The last-to-first segment is an edge of the tour; the linked list itself
 * is NOT circular (the last node's next field is null).
 *
 * Student work: complete the TODOs. Do not replace this structure with an
 * ArrayList, LinkedList, or any other Java collection.
 */
public class Tour implements TourInterface {
    // PROVIDED fields and node class; students write the list algorithms.
    private ListNode first;
    private ListNode last;
    private int count;

    public Tour() {
        // TODO 1: Initialize the empty tour's fields.
        first = null;
        last = null;
        count = 0;
    }

    @Override
    public int size() {
        // TODO 2: Return the number of points in the tour.
        return count;
    }

    @Override
    public void add(Point p) {
        ListNode added = new ListNode(p);
        last.setLink(p);
        last = p;
        count++;
        // TODO 3: Append a NEW node containing p at the end of the list.
        // Handle an empty list; keep last and count correct.
    }

    @Override
    public void print() {
        if(count == 0)
        {
            System.out.println("No nodes");
        }
        ListNode current = first;
        while(current != null)
        {
            System.out.println(current.toString());
            current = current.getLink();
        }
        // TODO 4: Traverse from first to last and print each Point in order.
        // Printing an empty tour should print nothing.
    }

    @Override
    public double distance() {
        if(count == 0)
        {
            return 0;
        }
        double x1 = 0.0;
        double y1 = 0.0;
        double x2 = 0.0;
        double y2 = 0.0;
        double totaldistance = 0.0;
        double distance = 0.0
        ListNode current = first;
        while(current != null)
        {
            
            distance = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
            totaldistance = totaldistance + distance;
            current = current.getLink();
        }
        // TODO 5: Add distances between successive nodes, PLUS the edge
        // from the final point back to the first point.
        // Return 0 for a tour with zero or one point.
        return -1;
    }

    @Override
    public void draw(Graphics g) {
        // TODO 6: Draw a small filled circle at every Point and draw the
        // line segments connecting consecutive Points. Draw the closing
        // edge from the LAST Point back to the FIRST Point too.
        // Point coordinates are doubles; Graphics uses integer pixels.
        // Empty and one-point tours must not crash.
    }

    @Override
    public void insertNearest(Point p) {
        // TODO 7 (main algorithm): Find the existing Point closest to p,
        // then insert a NEW node immediately AFTER that node.
        // An empty tour simply receives its first Point.
        // If two locations tie, select the FIRST closest one visited.
        // Update last if insertion occurs after the old last node.
        // Update count for every inserted point.
    }

    @Override
    public void insertSmallest(Point p) {
        // OPTIONAL EXTENSION (not required for 15-point core): Insert p
        // into the edge that adds the smallest extra tour distance.
        // Examine every edge, including the implicit last-to-first edge.
        throw new UnsupportedOperationException(
                "insertSmallest is an optional extension");
    }

    /** PROVIDED: each linked-list node stores one Point and its successor. */
    private static class ListNode {
        private Point data;
        private ListNode next;

        private ListNode(Point data, ListNode next) {
            this.data = data;
            this.next = next;
        }
    }
}
