import java.awt.Color;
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
        if(count == 0)
        {
            ListNode mrrp = new ListNode(p, null);
            first = mrrp;
            last = mrrp;
            count++;
        }
        else 
        {
            ListNode added = new ListNode(p, null);
            last.setLink(added);
            last = added;
            count++;
        }
        // TODO 3: Append a NEW node containing p at the end of the list.
        // Handle an empty list; keep last and count correct.
    }

    @Override
    public void print() {
        ListNode current = first;
        while(current != null)
        {
            System.out.println(current.getData());
            current = current.getLink();
        }
        // TODO 4: Traverse from first to last and print each Point in order.
        // Printing an empty tour should print nothing.
    }

    @Override
    public double distance() {
        if(count <= 1)
        {
            return 0;
        }
        ListNode current1 = first;
        ListNode current2 = first.getLink();

        double totaldistance = 0.0;
        
        while(current2 != null)
        {
            double distance = calcDistance(current1, current2);
            totaldistance = totaldistance + distance;
            current1 = current1.getLink();
            current2 = current2.getLink();
        }
        totaldistance += calcDistance(first, last);
        // TODO 5: Add distances between successive nodes, PLUS the edge
        // from the final point back to the first point.
        // Return 0 for a tour with zero or one point.
        return totaldistance;
    }

    @Override
    public void draw(Graphics g) {

        
        if(count == 0)
        {
            
        }
        else
        {
            ListNode current1 = first;
            ListNode current2 = first.getLink();        
            g.setColor(Color.BLACK);
            while(current2 != null)
            {
                int x1 = (int)current1.getData().getX();
                int y1 = (int)current1.getData().getY();
                int x2 = (int)current2.getData().getX();
                int y2 = (int)current2.getData().getY();
                current1 = current1.getLink();
                current2 = current2.getLink();
                g.drawLine(x1, y1, x2, y2);
            }
            int x1 = (int)first.getData().getX();
            int y1 = (int)first.getData().getY();
            int x2 = (int)last.getData().getX();
            int y2 = (int)last.getData().getY();
            g.drawLine(x1, y1, x2, y2);
        }

        ListNode current = first;

        g.setColor(Color.RED);
        while(current != null)
        {
            
            g.fillOval((int)current.getData().getX()-2, (int)current.getData().getY()-2, 4, 4);
            current = current.getLink();
        }
        // TODO 6: Draw a small filled circle at every Point and draw the
        // line segments connecting consecutive Points. Draw the closing
        // edge from the LAST Point back to the FIRST Point too.
        // Point coordinates are doubles; Graphics uses integer pixels.
        // Empty and one-point tours must not crash.
    }

    @Override
    public void insertNearest(Point p) {
        ListNode newNode = new ListNode(p, null);
        if(count == 0)
        {
            first = newNode;
            last = newNode;
            count++;
        }
        else
        {
            ListNode best = first;
            ListNode current = first;
            while(current != null)
            {
                if(calcDistance(newNode, current) < calcDistance(newNode, best))
                {
                    best = current;
                }
                current = current.getLink();
            }
            newNode.setLink(best.getLink());
            best.setLink(newNode);

            if(best == last) {
                last = newNode;
            }

            count++;
        }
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
        ListNode newNode = new ListNode(p, null);
        if(count == 0)
        {
            first = newNode;
            last = newNode;
            count++;
        }
        else
        {
            ListNode best = first;
            ListNode current = first;
            while(current.getLink() != null)
            {
                if(calcDistance(newNode, current) + calcDistance(newNode, current.getLink()) < calcDistance(newNode, best) + calcDistance(newNode, best.getLink()))
                {
                    best = current;
                }
                current = current.getLink();
            }
            ListNode meow;
            if(best == last)
            {
                meow = first;
            }
            else
            {
                meow = best.getLink();
            }
            if(calcDistance(newNode, first) + calcDistance(newNode, last) < calcDistance(newNode, best) + calcDistance(newNode, meow))
            {
                best = current;
            }
            newNode.setLink(best.getLink());
            best.setLink(newNode);

            if(best == last) {
                last = newNode;
            }

            count++;
        }
    }

    /** PROVIDED: each linked-list node stores one Point and its successor. */
    private static class ListNode {
        private Point data;
        private ListNode next;

        private ListNode(Point data, ListNode next) {
            this.data = data;
            this.next = next;
        }
        public ListNode getLink()
        {
            return next;
        }
        public void setLink(ListNode meow)
        {
            next = meow;
        }
        public Point getData()
        {
            return data;
        }
        public void setData(Point meow)
        {
            data = meow;
        }
    }
    public double calcDistance(ListNode meeow, ListNode mrrrp) //calc is short for calculator for those who are new to the stream
    {
                double x1 = meeow.getData().getX();
                double y1 = meeow.getData().getY();
                double x2 = mrrrp.getData().getX();
                double y2 = mrrrp.getData().getY();
                double distance = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
                return distance;
    }
}
