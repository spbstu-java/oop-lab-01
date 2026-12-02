package strategy;

import model.Point;

public interface MovementStrategy {
    String getName();

    void move(Point from, Point to);
}
