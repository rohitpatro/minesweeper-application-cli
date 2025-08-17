package com.app.minesweeper.integration;

import com.app.minesweeper.domain.*;
import com.app.minesweeper.renderer.impl.ConsoleGridRenderer;
import com.app.minesweeper.service.GameService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MinesweeperIntegrationTests {

    @Test
    @DisplayName("Should play a complete game successfully")
    void shouldPlayCompleteGameSuccessfully() {
        // Initialize game components
        MineField mineField = new MineField(5, 3); // 5x5 grid with 3 mines
        GameService gameService = new GameService(mineField);
        ConsoleGridRenderer renderer = new ConsoleGridRenderer();

        // Play the game by uncovering all non-mine cells
        for (int row = 0; row < 5; row++) {
            for (int col = 0; col < 5; col++) {
                Position pos = new Position(row, col);
                if (!mineField.isMine(pos)) {
                    gameService.uncover(pos);

                    // Game should continue or be won
                    GameStatus status = gameService.getStatus();
                    assertTrue(status == GameStatus.IN_PROGRESS || status == GameStatus.WON,
                            "Game should remain in progress or be won when uncovering safe cells");
                }
            }
        }

        // Game should be won after uncovering all safe cells
        assertEquals(GameStatus.WON, gameService.getStatus());

        // Verify all non-mine cells are uncovered
        for (int row = 0; row < 5; row++) {
            for (int col = 0; col < 5; col++) {
                Position pos = new Position(row, col);
                Cell cell = mineField.getCell(pos);
                if (cell.getType() == CellType.EMPTY) {
                    assertEquals(CellState.UNCOVERED, cell.getState(),
                            "All non-mine cells should be uncovered");
                }
            }
        }
    }

    @Test
    @DisplayName("Should handle complex game scenario with position parsing")
    void shouldHandleComplexGameScenario() {
        // Initialize game components
        MineField mineField = new MineField(8, 10); // 8x8 grid with 10 mines
        GameService gameService = new GameService(mineField);
        ConsoleGridRenderer renderer = new ConsoleGridRenderer();

        // Test position parsing and cell uncovering
        String[] positions = {"A1", "B2", "C3", "D4", "E5", "F6", "G7", "H8"};
        for (String pos : positions) {
            Position position = GameService.parsePosition(pos, 8);
            assertNotNull(position, "Position " + pos + " should be parsed successfully");

            gameService.uncover(position);
            if (mineField.isMine(position)) {
                assertEquals(GameStatus.LOST, gameService.getStatus(),
                        "Game should be lost after hitting a mine");
                break;
            } else {
                assertTrue(mineField.getCell(position).getState() == CellState.UNCOVERED,
                        "Cell should be uncovered after valid move");
            }
        }

        // Verify game state is consistent
        if (gameService.getStatus() == GameStatus.IN_PROGRESS) {
            // Check if any non-mine cells are still covered
            boolean hasRemainingCells = false;
            for (int row = 0; row < 8; row++) {
                for (int col = 0; col < 8; col++) {
                    Cell cell = mineField.getCell(new Position(row, col));
                    if (cell.getType() == CellType.EMPTY && cell.getState() == CellState.COVERED) {
                        hasRemainingCells = true;
                        break;
                    }
                }
            }
            assertTrue(hasRemainingCells, "Game in progress should have remaining covered cells");
        }
    }
}
