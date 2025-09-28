import java.io.*;
import java.util.Arrays;
import java.util.HashMap;
import javax.swing.*;
import java.awt.*;
import java.util.Scanner;

public class DrawingCanvas extends JComponent {

    private int width;
    private int height;
    private Alphabet alphabet;
    private JFrame frame;
    Scanner scan = new Scanner(System.in);
    HashMap<String, String> dictionary;
    Translator translate;

    public DrawingCanvas(int w, int h, JFrame f) throws FileNotFoundException, IOException {
        width = w;
        height = h;
        alphabet = new Alphabet();
        frame = f;
        dictionary = getDictionary(new File("dictionary.txt"));
        translate = new Translator(dictionary);
    }

    // Automatically called to draw
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;

        // Smooths rough edges to make better rendering
        RenderingHints rh = new RenderingHints(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.addRenderingHints(rh);

        translateAndDrawString(g2d, "I like to happily run in the blue sun every day", 50, 50, 5, 10, 50, 20);
    }

    public HashMap<String, String> getDictionary (File file) throws FileNotFoundException {
        Scanner read = new Scanner(file);
        HashMap<String, String> result = new HashMap<String, String>();
        while (read.hasNextLine()) {
            String[] currentLine = read.nextLine().split(":");
            result.put(currentLine[0], currentLine[1]);
        }
        return result;
    }

    public void translateAndDrawString(Graphics2D g2d, String str, int x, int y, int size, int spacing, int spaceLength, int lineBreak) {
        int distFromLeft = 0;
        int newLine = 0;
        str = translate.translateString(str);
        for (int i = 0; i < str.length(); i++) {
            if (distFromLeft + 160 * size / 10 + spacing > width) {
                distFromLeft = 0;
                newLine += 200 * size / 10 + lineBreak;
            }
            char character = str.charAt(i);
            if (Character.toString(character).equals("g")) {
                character = 'h';
            } else if (Character.toString(character).equals("k") || Character.toString(character).equals("q")) {
                character = 'c';
            } else if (Character.toString(character).equals("p")) {
                character = 'f';
            }
            if (!Character.toString(character).equals(" ")) {
                distFromLeft += alphabet.drawCharacter(g2d, character, (x + distFromLeft) * size / 5, (y + newLine) * size / 10 + newLine, size) + spacing;
            } else {
                distFromLeft += spaceLength + spacing;
            }
        }
    }
}