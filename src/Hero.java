import movement.MoveStrategy;
import movement.Point;

/** Герой (контекст): не знает, как именно он перемещается, это решает стратегия. */
public class Hero {
    private Point position;
    private MoveStrategy strategy;

    public Hero(Point position, MoveStrategy strategy) {
        this.position = position;
        setStrategy(strategy);
    }

    /** Сменить способ перемещения во время работы программы. */
    public void setStrategy(MoveStrategy strategy) {
        if (strategy == null) {
            throw new IllegalArgumentException("Способ перемещения не задан");
        }
        this.strategy = strategy;
    }

    /** Переместиться из текущей точки в указанную. */
    public void move(Point destination) {
        strategy.move(position, destination);
        position = destination;
    }

    public Point getPosition() {
        return position;
    }

    public MoveStrategy getStrategy() {
        return strategy;
    }
}
