package com.example.TIC_TAC_TOE.service;

import com.example.TIC_TAC_TOE.models.Player;

public interface GameListener {
    void onMoveMade(Player player, int row, int col);
    void onGameWon(Player player);
    void onGameDraw();
}
