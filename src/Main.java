import java.util.Random;

// A December-birthday themed scene: cake with candles, balloons, a gift box,
// confetti, and a light snow backdrop. Self-contained; only depends on Turtle.
public class Main {
    public static void main(String[] args) {
        Turtle t = new Turtle();
        t.speed(2);
        t.width(2);

        drawSnow(t);
        drawCake(t);
        drawBalloons(t);
        drawGift(t);
        drawConfetti(t);
    }

    // ---- low-level helpers: every shape is a path of absolute points ----

    static void drawPath(Turtle t, double[] xs, double[] ys, boolean closed) {
        t.up();
        t.setPosition(xs[0], ys[0]);
        t.down();
        for (int i = 1; i < xs.length; i++) {
            t.face(xs[i], ys[i]);
            t.forward(t.distance(xs[i], ys[i]));
        }
        if (closed) {
            t.face(xs[0], ys[0]);
            t.forward(t.distance(xs[0], ys[0]));
        }
        t.up();
    }

    static void drawRectAt(Turtle t, double cx, double cy, double w, double h) {
        double[] xs = {cx - w / 2, cx + w / 2, cx + w / 2, cx - w / 2};
        double[] ys = {cy - h / 2, cy - h / 2, cy + h / 2, cy + h / 2};
        drawPath(t, xs, ys, true);
    }

    static void drawCircleAt(Turtle t, double cx, double cy, double r) {
        int sides = 30;
        double[] xs = new double[sides];
        double[] ys = new double[sides];
        for (int i = 0; i < sides; i++) {
            double angle = 2 * Math.PI * i / sides;
            xs[i] = cx + r * Math.cos(angle);
            ys[i] = cy + r * Math.sin(angle);
        }
        drawPath(t, xs, ys, true);
    }

    static void drawTriangleAt(Turtle t, double x1, double y1, double x2, double y2, double x3, double y3) {
        drawPath(t, new double[]{x1, x2, x3}, new double[]{y1, y2, y3}, true);
    }

    // ---- scene pieces ----

    // December touch: scattered snowflakes behind the birthday scene.
    static void drawSnow(Turtle t) {
        Random rand = new Random(7);
        int flakeCount = 18;
        for (int i = 0; i < flakeCount; i++) {
            double x = -230 + rand.nextDouble() * 460;
            double y = 140 + rand.nextDouble() * 90;
            if (i % 2 == 0) {
                t.penColor("lightblue");
                drawPlusFlake(t, x, y, 6);
            } else {
                t.penColor("white");
                t.up();
                t.setPosition(x, y);
                t.dot("white", 4);
            }
        }
    }

    static void drawPlusFlake(Turtle t, double cx, double cy, double size) {
        drawPath(t, new double[]{cx - size, cx + size}, new double[]{cy, cy}, false);
        drawPath(t, new double[]{cx, cx}, new double[]{cy - size, cy + size}, false);
    }

    // Two-tier cake with 5 candles on top, each with a flame.
    static void drawCake(Turtle t) {
        t.penColor("saddlebrown");
        drawRectAt(t, 0, -35, 140, 50);

        t.penColor("pink");
        drawRectAt(t, 0, 10, 90, 40);

        double[] candleX = {-36, -18, 0, 18, 36};
        for (int i = 0; i < candleX.length; i++) {
            double cx = candleX[i];
            if (i % 2 == 0) {
                t.penColor("white");
            } else {
                t.penColor("hotpink");
            }
            drawRectAt(t, cx, 39, 6, 18);

            t.penColor("orange");
            drawTriangleAt(t, cx - 3, 48, cx + 3, 48, cx, 56);
        }
    }

    // A small cluster of balloons, each with a string and a knot.
    static void drawBalloons(Turtle t) {
        double[] bx = {-195, -165, -200, -170};
        double[] by = {55, 95, 125, 150};
        double[] br = {24, 20, 16, 14};
        String[] balloonColors = {"red", "gold", "mediumpurple"};

        for (int i = 0; i < bx.length; i++) {
            t.penColor(balloonColors[i % balloonColors.length]);
            drawCircleAt(t, bx[i], by[i], br[i]);

            t.penColor("gray");
            double knotY = by[i] - br[i] - 30;
            drawPath(t, new double[]{bx[i], bx[i]}, new double[]{by[i] - br[i], knotY}, false);

            t.up();
            t.setPosition(bx[i], knotY);
            t.dot("gray", 5);
        }
    }

    // A wrapped gift box with a ribbon cross and a bow.
    static void drawGift(Turtle t) {
        double boxCx = 180, boxCy = -10, boxW = 80, boxH = 60;

        t.penColor("royalblue");
        drawRectAt(t, boxCx, boxCy, boxW, boxH);

        t.penColor("gold");
        drawRectAt(t, boxCx, boxCy, 12, boxH);
        drawRectAt(t, boxCx, boxCy, boxW, 12);

        double topY = boxCy + boxH / 2;
        drawTriangleAt(t, boxCx - 18, topY, boxCx - 2, topY, boxCx - 10, topY + 16);
        drawTriangleAt(t, boxCx + 2, topY, boxCx + 18, topY, boxCx + 10, topY + 16);

        t.up();
        t.setPosition(boxCx, topY);
        t.dot("gold", 6);
    }

    // Confetti scattered over the whole scene, drawn last so it sits on top.
    static void drawConfetti(Turtle t) {
        Random rand = new Random(42);
        String[] confColors = {"red", "green", "blue", "orange", "purple"};
        int count = 26;

        for (int i = 0; i < count; i++) {
            double x = -230 + rand.nextDouble() * 460;
            double y = -230 + rand.nextDouble() * 460;
            t.penColor(confColors[i % confColors.length]);

            if (i % 2 == 0) {
                drawTriangleAt(t, x, y, x + 6, y, x + 3, y + 6);
            } else {
                drawPath(t, new double[]{x - 4, x + 4}, new double[]{y, y}, false);
            }
        }
    }
}
