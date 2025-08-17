package com.app.minesweeper.renderer;

import com.app.minesweeper.domain.MineField;

/**
 * Abstraction for rendering a MineField.
 */
public interface GridRenderer {
    void render(MineField mineField);
}
