package com.example.TIC_TAC_TOE.service;

import com.example.TIC_TAC_TOE.models.Board;
import com.example.TIC_TAC_TOE.models.Symbol;

public interface WinningStrategy {
    boolean checkWin(Board board, int row, int col, Symbol symbol);
}
