import javax.swing.*;
import java.awt.*;
import java.io.File;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            DrawingCanvas canvas = new DrawingCanvas(500, 500);

            JButton clearButt = new JButton("clear");
            JButton saveButt = new JButton("save");
            JButton colorButt = new JButton("choose color");

            clearButt.addActionListener(e -> canvas.clear());

            saveButt.addActionListener(e -> {
                JFileChooser chooser = new JFileChooser();
                chooser.setSelectedFile(new File("masterpiece.png"));

                if (chooser.showSaveDialog(null) == JFileChooser.APPROVE_OPTION) {
                    try {
                        canvas.saveImg(chooser.getSelectedFile());
                        JOptionPane.showMessageDialog(null, "img saved!");
                    } catch (Exception exception) {
                        JOptionPane.showMessageDialog(null, "couldnt save: " + exception.getMessage());
                    }
                }
            });
            colorButt.addActionListener(e -> {
                Color selectedColor = JColorChooser.showDialog(null, "choose color", Color.BLACK);

                if (selectedColor != null) { canvas.setDrawingColor(selectedColor);}
            });

            JPanel toolbar = new JPanel();

            toolbar.add(colorButt);
            toolbar.add(clearButt);
            toolbar.add(saveButt);

            JFrame frame = new JFrame("lesly");

            frame.setLayout(new BorderLayout());
            frame.add(toolbar, BorderLayout.NORTH);
            frame.add(canvas, BorderLayout.CENTER);

            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
    static int[] cartesianToImg(double x, double y, int width, int height) {
        int posX = (int) Math.round(x + width / 2.0);
        int posY = (int) Math.round(height / 2.0 - y);

        return new int[]{posX, posY};
    }
}