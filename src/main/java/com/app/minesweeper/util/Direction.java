package com.app.minesweeper.util;

/**
 * Represents the eight possible adjacent directions relative to a position.
 */
public enum Direction {
    UP(-1, 0), UP_RIGHT(-1, 1), RIGHT(0, 1), DOWN_RIGHT(1, 1), DOWN(1, 0), DOWN_LEFT(1, -1), LEFT(0, -1), UP_LEFT(-1, -1);

    private final int deltaRow;
    private final int deltaCol;

    Direction(int deltaRow, int deltaCol) {
        this.deltaRow = deltaRow;
        this.deltaCol = deltaCol;
    }

    public int getDeltaRow() {
        return deltaRow;
    }

    public int getDeltaCol() {
        return deltaCol;
    }
}
