package com.example;
public enum Direction {
    N("N"), 
    E("E"), 
    S("S"), 
    W("W");

    private final String value;

    Direction(String value) {
        this.value = value;
    }

   public Direction rotateRight() {
        return switch (this) {
            case N -> E;
            case E -> S;
            case S -> W;
            case W -> N;
        };
    }

    public Direction rotateLeft() {
        return switch (this) {
            case N -> W;
            case W -> S;
            case S -> E;
            case E -> N;
        };
    }

    public String value() {
        return value;
    }
}