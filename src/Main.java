import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

public class Main {
    public static void main(String[] args) {

//        int a = 255;
//        int r = 51;
//        int g = 102;
//        int b = 204;
//
//        int pixel = (a << 24) | (r << 16) | (g << 8) | b;
//
//        System.out.printf("pixel: 0x%08X%n", pixel);
//
//        int alpha = (pixel >>> 24) & 0xFF;
//        int red = (pixel >>> 16) & 0xFF;
//        int green = (pixel >>> 8) & 0xFF;
//        int blue = pixel & 0xFF;
//
//        System.out.println("alpha: " + alpha);
//        System.out.println("red: " + red);
//        System.out.println("green: " + green);
//        System.out.println("blue: " + blue);

        int width = 100;
        int height = 100;

        BufferedImage img = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);

        int black = Color.BLACK.getRGB();
        int red = Color.RED.getRGB();

        for (int h = 0; h < img.getHeight(); h++) {
            for (int w = 0; w < img.getWidth(); w++) {
                img.setRGB(w, h, black);
            }
        }

        // let's say rectangle starts in pos 20 20 and finishes in 80 80
        int startYPos = 20;
        int startXPos = 20;

        int endYPos = 80;
        int endXPos = 80;

        for (int h = startYPos; h <= endYPos; h++ ) {
            for (int w = startXPos; w <= endXPos; w++) {
                img.setRGB(w, h, red);
            }
        }

        try {
            ImageIO.write(img, "png", new File("rectangle.png"));
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}