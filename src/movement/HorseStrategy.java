package movement;

/** Перемещение на лошади. */
public class HorseStrategy implements MoveStrategy {
    private static final double SPEED = 15; // км/ч

    @Override
    public String getName() {
        return "На лошади";
    }

    @Override
    public void move(Point from, Point to) {
        double distance = from.distanceTo(to);
        System.out.printf("Герой скачет на лошади из %s в %s: %.1f км за %.1f ч%n",
                from, to, distance, distance / SPEED);
    }
}
