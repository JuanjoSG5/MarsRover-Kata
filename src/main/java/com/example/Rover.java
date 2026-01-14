package com.example;

import java.util.Optional;

public class Rover {

    private final Grid grid;

    Direction direction = Direction.N;
    Coordinate coordinate = new Coordinate(0,0);

    public Rover(Grid grid) {
        this.grid = grid;   
    }

    public String execute(String commands) {
        String obstaclePrefix = "";
        for (char c : commands.toCharArray()) {
            if (c == 'R') {
                direction = direction.rotateRight();
            }
            if (c == 'L') {
                direction = direction.rotateLeft();
            }
            if (c == 'M') {
                Optional<Coordinate> nextMove = grid.nextCoordinateFor(coordinate, direction);
                if (nextMove.isPresent()) coordinate = nextMove.get();
                else {
                    obstaclePrefix = "O:";
                    break;
                }
                
            }
        }
        return obstaclePrefix + coordinate.x() + ":" + coordinate.y() +":" + direction.value();
    }

    
}
