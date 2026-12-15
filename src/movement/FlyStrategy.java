package movement;

/** Перемещение по воздуху. */
public class FlyStrategy implements MoveStrategy {
    private static final double SPEED = 50; // км/ч

    @Override
    public String getName() {
        return "По воздуху";
    }

    @Override
    public void move(Point from, Point to) {
        double distance = from.distanceTo(to);
        System.out.printf("Герой летит из %s в %s: %.1f км за %.1f ч%n",
                from, to, distance, distance / SPEED);
    }
}
