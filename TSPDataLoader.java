import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

/** PROVIDED: reads the original classroom TSP file format. */
public final class TSPDataLoader {
    private TSPDataLoader() { }

    /** Header: width height. Remaining values: x y coordinate pairs. */
    public static DataSet read(String filename) throws IOException {
        try (Scanner input = new Scanner(Path.of(filename))) {
            input.useLocale(Locale.US);
            if (!input.hasNextInt()) throw new IOException("Missing width: " + filename);
            int width = input.nextInt();
            if (!input.hasNextInt()) throw new IOException("Missing height: " + filename);
            int height = input.nextInt();
            if (width <= 0 || height <= 0) {
                throw new IOException("Canvas width and height must be positive");
            }
            List<Point> points = new ArrayList<>();
            while (input.hasNext()) {
                if (!input.hasNextDouble()) {
                    throw new IOException("Invalid x coordinate: " + input.next());
                }
                double x = input.nextDouble();
                if (!input.hasNextDouble()) {
                    throw new IOException("Missing/invalid y coordinate after x=" + x);
                }
                double y = input.nextDouble();
                if (!Double.isFinite(x) || !Double.isFinite(y)) {
                    throw new IOException("Coordinates must be finite numbers");
                }
                points.add(new Point(x, y));
            }
            return new DataSet(width, height, points);
        }
    }

    public static final class DataSet {
        public final int width;
        public final int height;
        public final List<Point> points;

        private DataSet(int width, int height, List<Point> points) {
            this.width = width;
            this.height = height;
            this.points = List.copyOf(points);
        }
    }
}
