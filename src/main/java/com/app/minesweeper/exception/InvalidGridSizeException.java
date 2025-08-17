package com.app.minesweeper.exception;

public class InvalidGridSizeException extends RuntimeException {
    public InvalidGridSizeException(String message) {
        super(message);
    }
}
