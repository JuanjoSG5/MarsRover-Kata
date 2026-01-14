package com.example;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class Grid {
    
    private static final int MAX_WIDTH = 10;
    private static final int MAX_HEIGHT = 10;
    private List<Coordinate> obstacles = Collections.emptyList();
    
    public Grid(List<Coordinate> obstaclesCoordinates) {
        this.obstacles = obstaclesCoordinates;
    }

     public Optional<Coordinate> nextCoordinateFor(Coordinate coordinate, Direction direction) {
        int x = coordinate.x();
        int y = coordinate.y();

        switch (direction) {
            case N -> y = wrap(y + 1, MAX_HEIGHT);
            case S -> y = wrap(y - 1, MAX_HEIGHT);
            case E -> x = wrap(x + 1, MAX_WIDTH);
            case W -> x = wrap(x - 1, MAX_WIDTH);
        };

        for (Coordinate obstacle : obstacles) {
            if (obstacle.x() == x && obstacle.y() == y) {
                return Optional.empty();
            }
        }
        return Optional.of(new Coordinate(x, y));
       
    }

    private int wrap(int value, int limit) {
        return (value + limit) % limit;
    }
}
