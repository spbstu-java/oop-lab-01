package movement;

/** Точка на карте. */
public class Point {
    private final int x;
    private final int y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public double distanceTo(Point other) {
        return Math.hypot((double) other.x - x, (double) other.y - y);
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}
