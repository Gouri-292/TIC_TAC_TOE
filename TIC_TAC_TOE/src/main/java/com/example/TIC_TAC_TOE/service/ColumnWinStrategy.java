package com.example.TIC_TAC_TOE.service;

import com.example.TIC_TAC_TOE.models.Board;
import com.example.TIC_TAC_TOE.models.Symbol;
import org.springframework.stereotype.Component;

@Component
public class ColumnWinStrategy implements WinningStrategy {

    @Override
    public boolean checkWin(Board board, int row, int col, Symbol symbol) {
        for (int r = 0; r < board.getSize(); r++) {
            if (board.getCell(r, col) != symbol) return false;
        }
        return true;
    }
}
