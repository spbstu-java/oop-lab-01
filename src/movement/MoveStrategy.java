package movement;

/** Стратегия: общий интерфейс для всех способов перемещения. */
public interface MoveStrategy {

    /** Название способа, которое видит пользователь. */
    String getName();

    /** Переместиться из точки from в точку to. */
    void move(Point from, Point to);
}
