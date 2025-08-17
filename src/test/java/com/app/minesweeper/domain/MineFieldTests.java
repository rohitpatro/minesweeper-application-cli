package com.app.minesweeper.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MineFieldTests {

    @Test
    @DisplayName("Should create minefield with valid dimensions")
    void shouldCreateMineFieldWithValidDimensions() {
        MineField mineField = new MineField(8, 10);
        assertEquals(8, mineField.getSize());
    }

    @Test
    @DisplayName("Should initialize grid with correct number of mines")
    void shouldInitializeGridWithCorrectMineCount() {
        int size = 8;
        int mineCount = 10;
        MineField mineField = new MineField(size, mineCount);

        int actualMineCount = 0;
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (mineField.isMine(new Position(i, j))) {
                    actualMineCount++;
                }
            }
        }
        assertEquals(mineCount, actualMineCount);
    }

    @Test
    @DisplayName("Should correctly identify mine positions")
    void shouldCorrectlyIdentifyMinePositions() {
        MineField mineField = new MineField(8, 10);
        Position position = new Position(0, 0);
        boolean isMine = mineField.isMine(position);
        assertEquals(isMine, mineField.getCell(position).getType() == CellType.MINE);
    }

    @Test
    @DisplayName("Should calculate adjacent positions correctly")
    void shouldCalculateAdjacentPositionsCorrectly() {
        MineField mineField = new MineField(3, 0);
        Position center = new Position(1, 1);
        List<Position> adjacentPositions = mineField.getAdjacentPositions(center);

        // Center position should have 8 adjacent positions
        assertEquals(8, adjacentPositions.size());

        // Corner position should have 3 adjacent positions
        Position corner = new Position(0, 0);
        List<Position> cornerAdjacent = mineField.getAdjacentPositions(corner);
        assertEquals(3, cornerAdjacent.size());
    }


    @ParameterizedTest
    @ValueSource(ints = {0, 1, 5, 10})
    @DisplayName("Should handle different mine counts")
    void shouldHandleDifferentMineCounts(int mineCount) {
        MineField mineField = new MineField(5, mineCount);
        int actualMineCount = 0;
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (mineField.isMine(new Position(i, j))) {
                    actualMineCount++;
                }
            }
        }
        assertEquals(mineCount, actualMineCount);
    }


}
