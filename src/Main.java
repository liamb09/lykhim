import javax.swing.*;
import java.io.*;

public class Main {

    public static void main(String[] args) throws FileNotFoundException, IOException {
        int width = 1000;
        int height = 600;
        JFrame frame = new JFrame("Lykhim");
        DrawingCanvas dc = new DrawingCanvas(width, height, frame);
        frame.setSize(width, height);
        frame.add(dc);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
