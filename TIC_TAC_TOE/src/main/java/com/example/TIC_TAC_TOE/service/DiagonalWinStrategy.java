package com.example.TIC_TAC_TOE.service;

import com.example.TIC_TAC_TOE.models.Board;
import com.example.TIC_TAC_TOE.models.Symbol;
import org.springframework.stereotype.Component;

@Component
public class DiagonalWinStrategy implements WinningStrategy {

    @Override
    public boolean checkWin(Board board, int row, int col, Symbol symbol) {
        int size = board.getSize();
        boolean mainDiagonal = true;
        boolean antiDiagonal = true;

        for (int i = 0; i < size; i++) {
            if (board.getCell(i, i) != symbol) mainDiagonal = false;
            if (board.getCell(i, size - 1 - i) != symbol) antiDiagonal = false;
        }

        return mainDiagonal || antiDiagonal;
    }
}
