package com.app.minesweeper.renderer.impl;

import com.app.minesweeper.domain.*;
import com.app.minesweeper.renderer.GridRenderer;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ConsoleGridRenderer implements GridRenderer {

    @Override
    public void render(MineField mineField) {
        int size = mineField.getSize();

        // Print column headers
        System.out.print("  ");
        for (int c = 1; c <= size; c++) {
            System.out.print(c + " ");
        }
        System.out.println();

        // Print rows
        for (int row = 0; row < size; row++) {
            System.out.print(toLabel(row) + " ");
            for (int column = 0; column < size; column++) {
                Cell cell = mineField.getCell(new Position(row, column));
                if (cell.getState() == CellState.COVERED) {
                    System.out.print("* ");
                } else if (cell.getType() == CellType.MINE) {
                    System.out.print("X ");
                } else {
                    System.out.print(cell.getAdjacentMines() + " ");
                }
            }
            System.out.println();
        }
    }

    private String toLabel(int index) {
        StringBuilder label = new StringBuilder();
        int n = index;
        while (n >= 0) {
            int remainder = n % 26;
            label.insert(0, (char) ('A' + remainder));
            n = (n / 26) - 1;
        }
        return label.toString();
    }
}
