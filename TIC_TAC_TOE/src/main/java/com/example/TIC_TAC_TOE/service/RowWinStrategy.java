package com.example.TIC_TAC_TOE.service;

import com.example.TIC_TAC_TOE.models.Board;
import com.example.TIC_TAC_TOE.models.Symbol;
import org.springframework.stereotype.Component;

@Component
public class RowWinStrategy implements WinningStrategy {

    @Override
    public boolean checkWin(Board board, int row, int col, Symbol symbol) {
        for (int c = 0; c < board.getSize(); c++) {
            if (board.getCell(row, c) != symbol) return false;
        }
        return true;
    }
}
