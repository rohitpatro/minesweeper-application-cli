package com.app.minesweeper.service;

import com.app.minesweeper.domain.CellState;
import com.app.minesweeper.domain.GameStatus;
import com.app.minesweeper.domain.MineField;
import com.app.minesweeper.domain.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class GameServiceTests {

    private GameService gameService;
    private MineField mineField;

    @BeforeEach
    void setUp() {
        // Create a 5x5 grid with 5 mines for most tests
        mineField = new MineField(5, 5);
        gameService = new GameService(mineField);
    }

    @Test
    @DisplayName("Game should start with IN_PROGRESS status")
    void gameShouldStartWithInProgressStatus() {
        assertEquals(GameStatus.IN_PROGRESS, gameService.getStatus());
    }

    @Test
    @DisplayName("Game should be lost when uncovering a mine")
    void gameShouldBeLostWhenUncoveringMine() {
        // Find a mine position
        Position minePosition = null;
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                Position pos = new Position(i, j);
                if (mineField.isMine(pos)) {
                    minePosition = pos;
                    break;
                }
            }
            if (minePosition != null)
                break;
        }

        assertNotNull(minePosition, "Should find at least one mine");
        gameService.uncover(minePosition);
        assertEquals(GameStatus.LOST, gameService.getStatus());
    }

    @Test
    @DisplayName("Game should continue when uncovering safe cell")
    void gameShouldContinueWhenUncoveringSafeCell() {
        // Find a non-mine position
        Position safePosition = null;
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                Position pos = new Position(i, j);
                if (!mineField.isMine(pos)) {
                    safePosition = pos;
                    break;
                }
            }
            if (safePosition != null)
                break;
        }

        assertNotNull(safePosition, "Should find at least one safe cell");
        gameService.uncover(safePosition);
        assertEquals(GameStatus.IN_PROGRESS, gameService.getStatus());
    }

    @Test
    @DisplayName("Should auto-uncover adjacent empty cells")
    void shouldAutoUncoverAdjacentEmptyCells() {
        // Create a minefield with no mines for this test
        mineField = new MineField(3, 0);
        gameService = new GameService(mineField);

        gameService.uncover(new Position(1, 1));

        // All cells should be uncovered since there are no mines
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                assertEquals(CellState.UNCOVERED, mineField.getCell(new Position(i, j)).getState());
            }
        }
    }

    @Test
    @DisplayName("Game should be won when all safe cells are uncovered")
    void gameShouldBeWonWhenAllSafeCellsUncovered() {
        // Create a simple 2x2 field with 1 mine for easier testing
        mineField = new MineField(2, 1);
        gameService = new GameService(mineField);

        // Find and uncover all safe cells
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                Position pos = new Position(i, j);
                if (!mineField.isMine(pos)) {
                    gameService.uncover(pos);
                }
            }
        }

        assertEquals(GameStatus.WON, gameService.getStatus());
    }

}
