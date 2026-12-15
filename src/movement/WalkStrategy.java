package movement;

/** Перемещение пешком. */
public class WalkStrategy implements MoveStrategy {
    private static final double SPEED = 5; // км/ч

    @Override
    public String getName() {
        return "Пешком";
    }

    @Override
    public void move(Point from, Point to) {
        double distance = from.distanceTo(to);
        System.out.printf("Герой идет пешком из %s в %s: %.1f км за %.1f ч%n",
                from, to, distance, distance / SPEED);
    }
}
