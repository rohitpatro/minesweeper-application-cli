package com.app.minesweeper.domain;

import lombok.Value;

/**
 * Represents a position in the grid using zero-based row and column values.
 */
@Value
public class Position {
    int row;
    int column;
}
