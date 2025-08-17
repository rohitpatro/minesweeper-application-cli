package com.app.minesweeper.domain;

import lombok.Getter;
import lombok.Setter;

/**
 * A single cell in the MineField.
 */
@Getter
@Setter
public class Cell {

    private CellType type;
    private CellState state;
    private int adjacentMines;

    public Cell() {
        this.type = CellType.EMPTY;
        this.state = CellState.COVERED;
        this.adjacentMines = 0;
    }

    public boolean isMine() {
        return this.type == CellType.MINE;
    }

    public boolean isCovered() {
        return this.state == CellState.COVERED;
    }
}
