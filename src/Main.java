import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.Buffer;

public class Main {
    public static void main(String[] args) throws IOException {

        int width = 200;
        int height = 200;

        BufferedImage img = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);

        int black = Color.BLACK.getRGB();

        for (int h = 0; h < img.getHeight(); h++) {
            for (int w = 0; w < img.getWidth(); w++) {
                plotPoint(img, w, h, black);
            }
        }

        drawLineDDA(img, 20, 180, 20, 100, Color.GREEN.getRGB());
        drawLineDDA(img, 20, 180, 120, 30, Color.RED.getRGB());
        drawLineDDA(img, 100, 100, 10, 140, Color.BLUE.getRGB());


        ImageIO.write(img, "png", new File("dda.png"));

    }

    static int[] cartesianToImg(double x, double y, int width, int height) {
        int posX = (int) Math.round(x + width / 2);
        int posY = (int) Math.round(height / 2 - y);

        return new int[]{posX, posY};
    }

    static void plotPoint(BufferedImage img, int x, int y, int color) {
        if (x < 0 || x >= img.getWidth() || y < 0 || y >= img.getHeight()) {
            return;
        }
        img.setRGB(x, y, color);
    }

    static void drawLineDDA(BufferedImage img, int x1, int x2, int y1, int y2, int color) {
        int dx = x2 - x1;
        int dy = y2 - y1;

        int steps = Math.max(Math.abs(dx), Math.abs(dy));

        double xInc = dx / (double) steps;
        double yInc = dy / (double) steps;

        double x = x1;
        double y = y1;

        for (int i = 0; i <= steps; i++) {
            plotPoint(img, (int) x, (int) y, color);

            x += xInc;
            y += yInc;
        }
    }

    static void drawLineBresenham(BufferedImage img, int x1, int x2, int y1, int y2, int color) {
        int dx = Math.abs(x2 - x1);
        int dy = Math.abs(y2 - y1);

        // direction
        int sx = x1 < x2 ? 1 : -1;
        int sy = y1 < y2 ? 1 : -1;
        // how far the process has deviated from the ideal line
        int error = dx - dy;

        while (true) {
            plotPoint(img, x1, y1, color);

            if (x1 == x2 && y1 == y2) {break;}

            int e2 = 2 * error;

            // checking if we move in x
            if (e2 > -dy) {error -= dy; x1 += sx;}
            // checkin if we mvoe in y
            if (e2 < dx) {error += dx; y1 += sy;}
        }
    }
}