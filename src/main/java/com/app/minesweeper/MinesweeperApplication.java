package com.app.minesweeper;

import com.app.minesweeper.domain.GameStatus;
import com.app.minesweeper.domain.MineField;
import com.app.minesweeper.domain.Position;
import com.app.minesweeper.exception.InvalidGridSizeException;
import com.app.minesweeper.renderer.GridRenderer;
import com.app.minesweeper.renderer.impl.ConsoleGridRenderer;
import com.app.minesweeper.service.GameService;
import lombok.extern.slf4j.Slf4j;

import java.util.Scanner;

import static com.app.minesweeper.service.GameService.parsePosition;

/**
 * Console-based entry point for the Minesweeper game.
 */
@Slf4j
public class MinesweeperApplication {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            runGame();

            System.out.println("\nPress any key to play again, or Q to exit:");
            String input = scanner.nextLine();
            if (input.equalsIgnoreCase("Q")) {
                System.out.println("Goodbye!");
                break;
            }
        }
    }

    private static void runGame() {
        System.out.println("Welcome to Minesweeper!\n");

        // Ask for grid size with validation
        int size;
        while (true) {
            System.out.print("Enter the size of the grid (e.g. 4 for a 4x4 grid): ");
            String line = scanner.nextLine().trim();
            try {
                size = Integer.parseInt(line);
                if (size > 0) {
                    break;
                }
                throw new InvalidGridSizeException("Grid size must be a positive integer.");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }

        // Ask for number of mines with validation
        int maxMines = (int) Math.floor(size * size * 0.35);
        int mines;
        while (true) {
            System.out.print("Enter the number of mines to place on the grid (maximum is " + maxMines + "): ");
            String line = scanner.nextLine().trim();
            try {
                mines = Integer.parseInt(line);
                if (mines >= 0 && mines <= maxMines) {
                    break;
                }
                System.out.println("Please enter a number between 0 and " + maxMines + ".");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }

        // Create game and start normal flow
        MineField mineField = new MineField(size, mines);
        GameService gameService = new GameService(mineField);
        GridRenderer renderer = new ConsoleGridRenderer();

        renderer.render(mineField);

        while (gameService.getStatus() == GameStatus.IN_PROGRESS) {
            System.out.print("\nSelect a square to reveal (e.g. A1): ");
            String input = scanner.nextLine().trim().toUpperCase();

            Position position = parsePosition(input, size);
            if (position == null) {
                System.out.println("Invalid input, please try again.");
                continue;
            }

            gameService.uncover(position);
            renderer.render(mineField);
        }

        if (gameService.getStatus() == GameStatus.WON) {
            System.out.println("\nCongratulations, you have won the game!");
        } else {
            System.out.println("\nOh no, you detonated a mine! Game over.");
        }
    }


}
