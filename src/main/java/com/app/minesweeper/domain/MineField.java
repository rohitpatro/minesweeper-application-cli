package com.app.minesweeper.domain;

import com.app.minesweeper.util.Direction;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

// This class represents a minefield for the Minesweeper game.
public class MineField {

    private final int size;
    private final int numberOfMines;
    private final Cell[][] grid;

    // Constructor to initialize the minefield with a given size and number of mines.
    public MineField(int size, int numberOfMines) {
        this.size = size;
        this.numberOfMines = numberOfMines;
        this.grid = new Cell[size][size];
        initEmptyGrid();
        placeMinesRandomly();
        calculateAdjacency();
    }

    private void initEmptyGrid() {
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                grid[row][col] = new Cell();
            }
        }
    }

    private void placeMinesRandomly() {
        Random random = new Random();
        int placed = 0;
        while (placed < numberOfMines) {
            int row = random.nextInt(size);
            int col = random.nextInt(size);
            Cell cell = grid[row][col];
            if (cell.getType() == CellType.EMPTY) {
                cell.setType(CellType.MINE);
                placed++;
            }
        }
    }

    private void calculateAdjacency() {
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                Cell cell = grid[row][col];
                if (cell.getType() == CellType.EMPTY) {
                    int count = countAdjacentMines(new Position(row, col));
                    cell.setAdjacentMines(count);
                }
            }
        }
    }

    public int getSize() {
        return size;
    }

    public Cell getCell(Position position) {
        return grid[position.getRow()][position.getColumn()];
    }

    public boolean isMine(Position position) {
        return getCell(position).getType() == CellType.MINE;
    }

    public int countAdjacentMines(Position position) {
        int count = 0;
        for (Position adjacent : getAdjacentPositions(position)) {
            if (isMine(adjacent)) {
                count++;
            }
        }
        return count;
    }

    public List<Position> getAdjacentPositions(Position position) {
        List<Position> positions = new ArrayList<>();
        for (Direction direction : Direction.values()) {
            int newRow = position.getRow() + direction.getDeltaRow();
            int newCol = position.getColumn() + direction.getDeltaCol();
            if (newRow >= 0 && newRow < size && newCol >= 0 && newCol < size) {
                positions.add(new Position(newRow, newCol));
            }
        }
        return positions;
    }
}
