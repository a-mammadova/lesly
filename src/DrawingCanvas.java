import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.awt.event.MouseWheelEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class DrawingCanvas extends JPanel {
    private final BufferedImage img;

    private int previousX;
    private int previousY;

    private boolean drawing = false;

    private int currentColor = Color.BLACK.getRGB();


    public DrawingCanvas(int width, int height) {
        img = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);

        clear();

        setPreferredSize(new Dimension(width, height));
        setBackground(Color.WHITE);

        initMouseListeners();
    }

    private void initMouseListeners() {

        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                handleMousePressed(e);
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                handleMouseReleased(e);
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                super.mouseEntered(e);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                super.mouseExited(e);
            }

            @Override
            public void mouseWheelMoved(MouseWheelEvent e) {
                super.mouseWheelMoved(e);
            }

        });

        addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                handleMouseDragged(e);
            }

            @Override
            public void mouseMoved(MouseEvent e) {
                super.mouseMoved(e);
            }
        });
    }

    private void handleMousePressed(MouseEvent e) {

        System.out.println("mouse pressed at -> " + e.getX() + ", " + e.getY());

        previousX = e.getX();
        previousY = e.getY();

        drawing = true;

        plotPoint(previousX, previousY, currentColor);

        repaint();
    }

    private void handleMouseReleased(MouseEvent e) { drawing = false; }

    private void handleMouseDragged(MouseEvent e) {

        if (!drawing) {return; }

        System.out.println("mouse dragged");

        int x = e.getX();
        int y = e.getY();

        drawLineBresenham(previousX, x, previousY, y, currentColor);

        previousX = x;
        previousY = y;

        repaint();
    }


    public void setDrawingColor(Color color) {currentColor = color.getRGB();}

    private void plotPoint(int x, int y, int color) {
        if (x < 0 || x >= img.getWidth() || y < 0 || y >= img.getHeight()) {
            return;
        }
        img.setRGB(x, y, color);
    }

    private void drawLineDDA(int x1, int x2, int y1, int y2, int color) {
        int dx = x2 - x1;
        int dy = y2 - y1;

        int steps = Math.max(Math.abs(dx), Math.abs(dy));

        if (steps == 0) { plotPoint(x1, y1, color); return; }

        double xInc = dx / (double) steps;
        double yInc = dy / (double) steps;

        double x = x1;
        double y = y1;

        for (int i = 0; i <= steps; i++) {
            plotPoint((int) Math.round(x), (int) Math.round(y), color);

            x += xInc;
            y += yInc;
        }
    }

    private void drawLineBresenham(int x1, int x2, int y1, int y2, int color) {
        int dx = Math.abs(x2 - x1);
        int dy = Math.abs(y2 - y1);

        // dir
        int sx = x1 < x2 ? 1 : -1;
        int sy = y1 < y2 ? 1 : -1;

        // how far the process has deviated from the ideal line
        int error = dx - dy;

        while (true) {
            plotPoint(x1, y1, color);

            if (x1 == x2 && y1 == y2) {break;}

            int e2 = 2 * error;

            // move x / y
            if (e2 > -dy) {error -= dy; x1 += sx;}

            if (e2 < dx) {error += dx; y1 += sy;}
        }
    }

    private void drawCircle(int centerX, int centerY, int radius, int color) {
        int x = 0;
        int y = radius;

        int p = 1 - radius;

        while (x <= y) {

            // 8 symmetric point
            plotPoint(centerX + x, centerY + y, color);
            plotPoint(centerX - x, centerY - y, color);
            plotPoint(centerX + x, centerY - y, color);
            plotPoint(centerX - x, centerY + y, color);

            plotPoint(centerX + y, centerY + x, color);
            plotPoint(centerX - y, centerY - x, color);
            plotPoint(centerX + y, centerY - x, color);
            plotPoint(centerX - y, centerY + x, color);

            x++;

            if (p < 0) { p += (2 * x) + 1; }
            else { y--; p += 2 * (x - y) + 1; }
        }
    }

    public void clear() {
        Graphics2D g = img.createGraphics();
        g.setColor(Color.WHITE);
        g.fillRect(0,0, img.getWidth(), img.getHeight());
        g.dispose();

        // i think its like returning to the default color thing in love2d
        repaint();
    }

    public void saveImg(File file) throws IOException {
        ImageIO.write(img, "png", file);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(img, 0, 0, null);
    }
}
