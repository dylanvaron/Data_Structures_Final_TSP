import java.io.IOException;
import java.util.List;

/** PROVIDED: load a TSP file, compare input order vs. an insertion heuristic. */
public class TSPClientDriver {
    public static void main(String[] args) {
        String filename = args.length >= 1 ? args[0] : "data/tsp5.txt";
        String mode = args.length >= 2 ? args[1].toLowerCase() : "nearest";
        if (!mode.equals("nearest") && !mode.equals("append") && !mode.equals("smallest")) {
            System.err.println("Usage: java TSPClientDriver [file] [nearest|append|smallest]");
            return;
        }
        try {
            TSPDataLoader.DataSet data = TSPDataLoader.read(filename);







            System.out.println("File: " + filename);
            System.out.println("Width: " + data.width);
            System.out.println("Height: " + data.height);
            System.out.println("Number of points: " + data.points.size());

            for (Point p : data.points) {
                System.out.println(p.getX() + ", " + p.getY());
}









            Tour baseline = new Tour();
            Tour selected = new Tour();
            List<Point> points = data.points;

            long start = System.nanoTime();
            for (Point p : points) baseline.add(p);
            long baselineNanos = System.nanoTime() - start;

            start = System.nanoTime();
            for (Point p : points) {
                switch (mode) {
                    case "nearest": selected.insertNearest(p); break;
                    case "smallest": selected.insertSmallest(p); break; // extension
                    default: selected.add(p);
                }
            }
            long selectedNanos = System.nanoTime() - start;

            double baselineDistance = baseline.distance();
            double chosenDistance = selected.distance();
            System.out.println("TRAVELING SALESPERSON");
            System.out.println("File: " + filename);
            System.out.println("Points loaded: " + points.size());
            System.out.printf("Input-order tour: %,.2f (%.3f ms)%n",
                    baselineDistance, baselineNanos / 1_000_000.0);
            System.out.printf("%-16s %,.2f (%.3f ms)%n",
                    mode + " tour:", chosenDistance, selectedNanos / 1_000_000.0);
            if (baselineDistance > 0.0) {
                double improvement = 100.0 * (baselineDistance - chosenDistance)
                        / baselineDistance;
                System.out.printf("Change vs. input order: %.1f%%%n", improvement);
            }
            if (points.size() <= 8) {
                System.out.println("\nSelected visit order:");
                selected.print();
            }
            TourViewer.show(filename, baseline, selected, mode,
                            data.width, data.height);
        } catch (IOException e) {
            System.err.println("Cannot load data: " + e.getMessage());
        } catch (UnsupportedOperationException e) {
            System.err.println("Feature not implemented yet: " + e.getMessage());
        }
    }
}
