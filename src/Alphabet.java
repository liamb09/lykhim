import java.awt.*;
import java.awt.geom.*;

public class Alphabet {

    public Alphabet () {}

    public double drawCharacter (Graphics2D g2d, char character, double x, double y, double size) {
        // Letter container
        g2d.setStroke(new BasicStroke(1));
        //drawRectangleOutline(g2d, x, y, 100*size/10, 200*size/10);
        // Sets thickness
        g2d.setStroke(new BasicStroke((float) size/2));
        // Curve drawer
        Path2D.Double curve = new Path2D.Double();
        // Line path drawer
        Path2D.Double shape = new Path2D.Double();
        // Ellipse drawer
        Ellipse2D.Double e = new Ellipse2D.Double();
        g2d.setColor(Color.BLACK);

        switch (character) {
            case 'a':
                curve = new Path2D.Double();
                curve.moveTo(50*size/10+x, 100*size/10+y);
                curve.curveTo(x, 100*size/10+y,
                        -20*size/10+x, 200*size/10+y,
                        25*size/10+x, 200*size/10+y);
                g2d.draw(curve);

                curve = new Path2D.Double();
                curve.moveTo(50*size/10+x, 100*size/10+y);
                curve.curveTo(100*size/10+x, 100*size/10+y,
                        65*size/10+x, 200*size/10+y,
                        100*size/10+x, 200*size/10+y);
                g2d.draw(curve);

                curve = new Path2D.Double();
                curve.moveTo(25*size/10+x, 200*size/10+y);
                curve.curveTo(85*size/10+x, 200*size/10+y,
                        100*size/10+x, 100*size/10+y,
                        100*size/10+x, 100*size/10+y);
                g2d.draw(curve);

                return 100*size/10;
            case 'b':
                drawRectangleOutline(g2d, x+10*size/10, y+120*size/10, 60*size/10, 60*size/10);

                g2d.drawLine((int) (x), (int) (190*size/10+y), (int) (80*size/10+x), (int) (110*size/10+y));

                return 80*size/10;
            case 'c':
                g2d.drawLine((int) (x), (int) (100*size/10+y), (int) (100*size/10+x), (int) (100*size/10+y));

                curve = new Path2D.Double();
                curve.moveTo(20*size/10+x, 100*size/10+y);
                curve.curveTo(x, 150*size/10+y, 10*size/10+x, 240*size/10+y, 90*size/10+x, 180*size/10+y);
                g2d.draw(curve);

                return 100*size/10;
            case 'd':
                Path2D.Double tri = new Path2D.Double();
                tri.moveTo(x, 200*size/10+y);
                tri.lineTo(50*size/10+x, 100*size/10+y);
                tri.lineTo(100*size/10+x, 200*size/10+y);
                tri.closePath();
                g2d.draw(tri);

                return 100*size/10;
            case 'e':
                shape = new Path2D.Double();
                shape.moveTo(x, 100*size/10+y);
                shape.lineTo(x, 200*size/10+y);
                shape.lineTo(90*size/10+x, 200*size/10+y);
                shape.lineTo(90*size/10+x, 100*size/10+y);
                g2d.draw(shape);

                drawDot(g2d, 45*size/10+x, 85*size/10+y, size/2);
                return 90*size/10;
            case 'f':
                curve = new Path2D.Double();
                curve.moveTo(x, 200*size/10+y);
                curve.curveTo(80*size/10+x, 200*size/10+y, x, y, 80*size/10+x, y);
                g2d.draw(curve);

                g2d.drawLine((int) (24*size/10+x), (int) (90*size/10+y), (int) (56*size/10+x), (int) (90*size/10+y));
                g2d.drawLine((int) (24*size/10+x), (int) (110*size/10+y), (int) (56*size/10+x), (int) (110*size/10+y));

                return 80*size/10;
            case 'h':
                e = new Ellipse2D.Double(+x, 100*size/10+y, 80*size/10, 100*size/10);
                g2d.setColor(Color.BLACK);
                g2d.draw(e);

                curve = new Path2D.Double();
                curve.moveTo(80*size/10+x, 150*size/10+y);
                curve.curveTo(90*size/10+x, -30*size/10+y, x, y, x, 50*size/10+y);
                g2d.draw(curve);

                return 80*size/10;
            case 'i':
                g2d.drawLine((int) (20*size/10+x), (int) (200*size/10+y), (int) (20*size/10+x), (int) (100*size/10+y));
                g2d.drawLine((int) (x), (int) (90*size/10+y), (int) (20*size/10+x), (int) (70*size/10+y));
                g2d.drawLine((int) (40*size/10+x), (int) (90*size/10+y), (int) (20*size/10+x), (int) (70*size/10+y));

                return 40*size/10;
            case 'j':
                g2d.drawLine((int) (x), (int) (200*size/10+y), (int) (40*size/10+x), (int) (100*size/10+y));
                g2d.drawLine((int) (80*size/10+x), (int) (200*size/10+y), (int) (40*size/10+x), (int) (100*size/10+y));
                g2d.drawLine((int) (x), (int) (75*size/10+y), (int) (40*size/10+x), (int) (175*size/10+y));
                g2d.drawLine((int) (80*size/10+x), (int) (75*size/10+y), (int) (40*size/10+x), (int) (175*size/10+y));

                return 80*size/10;
            case 'l':
                curve = new Path2D.Double();
                curve.moveTo(x, 200*size/10+y);
                curve.curveTo(80*size/10+x, 200*size/10+y, x, y, 80*size/10+x, y);
                g2d.draw(curve);

                g2d.drawLine((int) (24*size/10+x), (int) (100*size/10+y), (int) (56*size/10+x), (int) (100*size/10+y));

                return 80*size/10;
            case 'm':
                shape = new Path2D.Double();
                shape.moveTo(x, 100*size/10+y);
                shape.lineTo(x, 200*size/10+y);
                shape.lineTo(80*size/10+x, 100*size/10+y);
                shape.lineTo(80*size/10+x, 200*size/10+y);
                g2d.draw(shape);

                return 90*size/10;
            case 'n':
                shape = new Path2D.Double();
                shape.moveTo(x, 100*size/10+y);
                shape.lineTo(x, 200*size/10+y);
                shape.lineTo(80*size/10+x, 100*size/10+y);
                shape.lineTo(80*size/10+x, 200*size/10+y);
                g2d.draw(shape);

                drawDot(g2d, 40*size/10+x, 85*size/10+y, size/2);

                return 90*size/10;
            case 'o':
                e = new Ellipse2D.Double(x, 110*size/10+y, 80*size/10, 80*size/10);
                g2d.setColor(Color.BLACK);
                g2d.draw(e);

                g2d.drawLine((int) (x), (int) (190*size/10+y), (int) (80*size/10+x), (int) (110*size/10+y));

                return 80*size/10;
            case 'r':
                g2d.drawLine((int) (20*size/10+x), (int) (200*size/10+y), (int) (20*size/10+x), (int) (100*size/10+y));

                curve = new Path2D.Double();
                curve.moveTo(x, 90*size/10+y);
                curve.curveTo(10*size/10+x, 75*size/10+y, 30*size/10+x, 75*size/10+y, 40*size/10+x, 90*size/10+y);
                g2d.draw(curve);

                return 40*size/10;
            case 's':
                shape = new Path2D.Double();
                shape.moveTo(x, 200*size/10+y);
                shape.lineTo(80*size/10+x, 100*size/10+y);
                shape.lineTo(80*size/10+x, 200*size/10+y);
                shape.lineTo(x, 100*size/10+y);
                g2d.draw(shape);

                return 80*size/10;
            case 'ô':
                e = new Ellipse2D.Double(x, 110*size/10+y, 80*size/10, 80*size/10);
                g2d.setColor(Color.BLACK);
                g2d.draw(e);

                g2d.drawLine((int) (x), (int) (190*size/10+y), (int) (80*size/10+x), (int) (110*size/10+y));

                e = new Ellipse2D.Double(30*size/10+x, 70*size/10+y, 20*size/10, 20*size/10);
                g2d.setColor(Color.BLACK);
                g2d.draw(e);

                return 80*size/10;
            case 'u':
                curve = new Path2D.Double();
                curve.moveTo(x, 100*size/10+y);
                curve.curveTo(x, 150*size/10+y, 5*size/10+x, 200*size/10+y, 40*size/10+x, 200*size/10+y);
                g2d.draw(curve);

                curve = new Path2D.Double();
                curve.moveTo(80*size/10+x, 100*size/10+y);
                curve.curveTo(80*size/10+x, 150*size/10+y, 75*size/10+x, 200*size/10+y, 40*size/10+x, 200*size/10+y);
                g2d.draw(curve);

                g2d.drawLine((int) (5*size/10+x), (int) (75*size/10+y), (int) (75*size/10+x), (int) (75*size/10+y));

                return 80*size/10;
            case 'v':
                shape = new Path2D.Double();
                shape.moveTo(x, 100*size/10+y);
                shape.lineTo(40*size/10+x, 200*size/10+y);
                shape.lineTo(80*size/10+x, 100*size/10+y);
                g2d.draw(shape);

                drawDot(g2d, 40*size/10+x, 85*size/10+y, size/2);

                return 80*size/10;
            case 'w':
                shape = new Path2D.Double();
                shape.moveTo(x, 100*size/10+y);
                shape.lineTo(40*size/10+x, 200*size/10+y);
                shape.lineTo(80*size/10+x, 100*size/10+y);
                g2d.draw(shape);

                drawDot(g2d, 25*size/10+x, 85*size/10+y, size/2);
                drawDot(g2d, 55*size/10+x, 85*size/10+y, size/2);

                return 80*size/10;
            case 'x':
                shape = new Path2D.Double();
                shape.moveTo(x, 100*size/10+y);
                shape.lineTo(80*size/10+x, 200*size/10+y);
                shape.lineTo(x, 200*size/10+y);
                shape.lineTo(80*size/10+x, 100*size/10+y);
                g2d.draw(shape);

                return 80*size/10;
            case 'y':
                g2d.drawLine((int) (x), (int) (200*size/10+y), (int) (100*size/10+x), (int) (y));
                g2d.drawLine((int) (50*size/10+x), (int) (100*size/10+y), (int) (100*size/10+x), (int) (200*size/10+y));

                return 100*size/10;
            case 'z':
                curve = new Path2D.Double();
                curve.moveTo(x, 200*size/10+y);
                curve.curveTo(60*size/10+x, 200*size/10+y, 80*size/10+x, 90*size/10+y, 40*size/10+x, 90*size/10+y);
                g2d.draw(curve);

                curve = new Path2D.Double();
                curve.moveTo(80*size/10+x, 200*size/10+y);
                curve.curveTo(20*size/10+x, 200*size/10+y, x, 90*size/10+y, 40*size/10+x, 90*size/10+y);
                g2d.draw(curve);

                return 80*size/10;
            case 'ö':
                drawRectangleOutline(g2d, x+10*size/10, y+120*size/10, 60*size/10, 60*size/10);

                g2d.drawLine((int) (x), (int) (190*size/10+y), (int) (80*size/10+x), (int) (110*size/10+y));

                drawDot(g2d, 45*size/10+x, 85*size/10+y, size/2);

                return 80*size/10;
            case '/':
                curve = new Path2D.Double();
                curve.moveTo(-30*size/10+x, 225*size/10+y);
                curve.curveTo(50*size/10+x, 225*size/10+y, -30*size/10+x, -25*size/10+y, 50*size/10+x, -25*size/10+y);
                g2d.draw(curve);

                return 20*size/10;
            case 'I':
                g2d.drawLine((int) (20*size/10+x), (int) (200*size/10+y), (int) (20*size/10+x), (int) (y));
                g2d.drawLine((int) (x), (int) (110*size/10+y), (int) (20*size/10+x), (int) (90*size/10+y));
                g2d.drawLine((int) (40*size/10+x), (int) (110*size/10+y), (int) (20*size/10+x), (int) (90*size/10+y));

                return 40*size/10;
            case 't':
                curve = new Path2D.Double();
                curve.moveTo(60*size/10+x, y);
                curve.curveTo(80*size/10+x, 230*size/10+y, x, 230*size/10+y, x, 150*size/10+y);
                g2d.draw(curve);

                curve = new Path2D.Double();
                curve.moveTo(x, 150*size/10+y);
                curve.curveTo(x, 110*size/10+y, 160*size/10+x, 110*size/10+y, 160*size/10+x, 150*size/10+y);
                g2d.draw(curve);

                curve = new Path2D.Double();
                curve.moveTo(100*size/10+x, y);
                curve.curveTo(80*size/10+x, 230*size/10+y, 160*size/10+x, 230*size/10+y, 160*size/10+x, 150*size/10+y);
                g2d.draw(curve);

                return 160*size/10;
        }
        return 100*size/10;
    }

    private void drawRectangleOutline (Graphics2D g2d, double x, double y, double width, double height) {
        Path2D.Double rect = new Path2D.Double();
        rect.moveTo(x, y);
        rect.lineTo(x+width, y);
        rect.lineTo(x+width, y+height);
        rect.lineTo(x, y+height);
        rect.closePath();
        g2d.draw(rect);
    }

    private void drawDot (Graphics2D g2d, double x, double y, double r) {
        Ellipse2D.Double e = new Ellipse2D.Double(x-r, y-r, 2*r, 2*r);
        g2d.setColor(Color.BLACK);
        g2d.fill(e);
    }

}