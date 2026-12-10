import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GraphicsEnvironment;
import java.awt.RenderingHints;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

/** PROVIDED: Swing renderer. Students implement Tour.draw(Graphics), not this file. */
public final class TourViewer {
    private TourViewer() { }

    public static void show(String filename, Tour baseline, Tour improved,
                            String algorithm, int width, int height) {
        if (GraphicsEnvironment.isHeadless()) {
            System.out.println("(Graphics unavailable; the text report is still complete.)");
            return;
        }
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Traveling Salesperson - " + filename);
            JPanel row = new JPanel(new java.awt.GridLayout(1, 2, 8, 0));
            row.add(new TourPanel("Input order", baseline, width, height));
            row.add(new TourPanel(algorithm, improved, width, height));
            frame.setContentPane(row);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }

    private static final class TourPanel extends JPanel {
        private final String label;
        private final Tour tour;
        private final int virtualWidth;
        private final int virtualHeight;

        private TourPanel(String label, Tour tour, int virtualWidth, int virtualHeight) {
            this.label = label;
            this.tour = tour;
            this.virtualWidth = virtualWidth;
            this.virtualHeight = virtualHeight;
            setPreferredSize(new Dimension(470, 510));
            setBackground(Color.WHITE);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D canvas = (Graphics2D) g.create();
            try {
                canvas.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);
                canvas.setColor(new Color(18, 36, 62));
                canvas.drawString(label + " | " + tour.size() + " points", 12, 18);
                canvas.drawString(String.format("Tour length: %,.2f", tour.distance()), 12, 35);
                int top = 50;
                int margin = 22;
                int areaW = getWidth() - 2 * margin;
                int areaH = getHeight() - top - margin;
                canvas.setColor(new Color(230, 235, 243));
                canvas.drawRect(margin, top, areaW, areaH);
                canvas.translate(margin, top);
                canvas.scale(areaW / (double) virtualWidth,
                             areaH / (double) virtualHeight);
                canvas.setStroke(new BasicStroke(1.5f));
                canvas.setColor(new Color(28, 112, 185));
                tour.draw(canvas);
            } finally {
                canvas.dispose();
            }
        }
    }
}
