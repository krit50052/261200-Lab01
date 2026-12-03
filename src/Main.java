public class Main {
    public static void main(String[] args) {
        Turtle t = new Turtle();
        t.speed(5);

        t.penColor("red");
        drawPolygon(t, 100, 4); // square

        moveTo(t, 150, 0);
        t.penColor("green");
        drawPolygon(t, 100, 3); // triangle

        moveTo(t, 300, 0);
        t.penColor("blue");
        drawCircle(t, 60);

        moveTo(t, -250, -50);
        drawSpiralStar(t, 48, 91, 4);

    }

    static void drawPolygon(Turtle t, double side, int sides) {
        double angle = 360.0 / sides;
        for (int i = 0; i < sides; i++) {
            t.forward(side);
            t.left(angle);
        }
    }


    static void drawCircle(Turtle t, double radius) {
        int steps = 36;
        double stepLength = 2 * Math.PI * radius / steps;
        drawPolygon(t, stepLength, steps);
    }


    static void moveTo(Turtle t, double x, double y) {
        t.up();
        t.setPosition(x, y, 0);
        t.down();
    }

    // Loop + if-else: each lap grows and the color cycles through 4 options.
    static void drawSpiralStar(Turtle t, int laps, double turnAngle, double growth) {
        for (int i = 1; i <= laps; i++) {
            if (i % 4 == 0) {
                t.penColor("red");
            } else if (i % 4 == 1) {
                t.penColor("blue");
            } else if (i % 4 == 2) {
                t.penColor("green");
            } else {
                t.penColor("orange");
            }
            t.forward(i * growth);
            t.left(turnAngle);
        }
    }

}