package com.app.minesweeper.service;

import com.app.minesweeper.domain.*;
import com.app.minesweeper.util.Direction;
import lombok.Getter;

import java.util.HashSet;
import java.util.Set;

/**
 * Service class for managing the game logic of Minesweeper.
 * It handles uncovering cells, checking game status, and parsing positions.
 */
public class GameService {

    private final MineField mineField;

    @Getter
    private GameStatus status = GameStatus.IN_PROGRESS;

    public GameService(MineField mineField) {
        this.mineField = mineField;
    }

    // Parses a position string (e.g. "A1", "B2", "Z10") into a Position object.
    public static Position parsePosition(String input, int size) {
        if (input == null || input.length() < 2) {
            return null;
        }
        input = input.trim().toUpperCase();

        // Separate letter part (row) and number part (column)
        int i = 0;
        while (i < input.length() && Character.isLetter(input.charAt(i))) {
            i++;
        }

        if (i == 0 || i >= input.length()) {
            return null; // no row label or missing column part
        }

        String rowPart = input.substring(0, i);
        String colPart = input.substring(i);

        // Convert rowPart (e.g. A, Z, AA, AB) to index
        int row = 0;
        for (char c : rowPart.toCharArray()) {
            if (c < 'A' || c > 'Z') return null;
            row = row * 26 + (c - 'A' + 1);
        }
        row -= 1; // 0-based index

        try {
            int col = Integer.parseInt(colPart) - 1; // 0-based index
            if (row >= 0 && row < size && col >= 0 && col < size) {
                return new Position(row, col);
            }
        } catch (NumberFormatException ignored) {
        }

        return null;
    }


    /**
     * Uncovers the cell at the given position.
     * If the cell contains a mine, the game is lost.
     * If the cell is empty and has no adjacent mines, recursively uncover neighbors.
     */
    public void uncover(Position position) {
        if (status != GameStatus.IN_PROGRESS) {
            return;
        }

        Cell cell = mineField.getCell(position);
        if (cell.getState() == CellState.UNCOVERED) {
            return;
        }

        if (cell.getType() == CellType.MINE) {
            cell.setState(CellState.UNCOVERED);
            status = GameStatus.LOST;
            return;
        }

        expandUncover(position, new HashSet<>());

        if (allNonMineCellsUncovered()) {
            status = GameStatus.WON;
        }
    }

    /**
     * Uncovers the cell and its neighbors if the cell is empty
     *
     * @param position
     * @param visited
     */
    private void expandUncover(Position position, Set<Position> visited) {
        if (visited.contains(position)) {
            return;
        }

        visited.add(position);
        Cell cell = mineField.getCell(position);
        cell.setState(CellState.UNCOVERED);

        if (cell.getAdjacentMines() > 0) {
            return;
        }

        for (Direction direction : Direction.values()) {
            int newRow = position.getRow() + direction.getDeltaRow();
            int newCol = position.getColumn() + direction.getDeltaCol();
            if (newRow >= 0 && newRow < mineField.getSize() && newCol >= 0 && newCol < mineField.getSize()) {
                expandUncover(new Position(newRow, newCol), visited);
            }
        }
    }

    /**
     * Checks if all non-mine cells are uncovered.
     *
     * @return
     */
    private boolean allNonMineCellsUncovered() {
        for (int row = 0; row < mineField.getSize(); row++) {
            for (int column = 0; column < mineField.getSize(); column++) {
                Cell cell = mineField.getCell(new Position(row, column));
                if (cell.getType() == CellType.EMPTY && cell.getState() == CellState.COVERED) {
                    return false;
                }
            }
        }
        return true;
    }
}
