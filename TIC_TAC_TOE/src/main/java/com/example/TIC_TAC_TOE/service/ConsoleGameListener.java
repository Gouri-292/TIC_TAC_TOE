package com.example.TIC_TAC_TOE.service;

import com.example.TIC_TAC_TOE.models.Player;
import org.springframework.stereotype.Component;

@Component
public class ConsoleGameListener implements GameListener {

    @Override
    public void onMoveMade(Player player, int row, int col) {
        System.out.println(player.getName() + " played at (" + row + ", " + col + ")");
    }

    @Override
    public void onGameWon(Player player) {
        System.out.println(player.getName() + " wins!");
    }

    @Override
    public void onGameDraw() {
        System.out.println("Game ended in a draw!");
    }
}
