package com.example.TIC_TAC_TOE.service;

import com.example.TIC_TAC_TOE.models.Board;
import com.example.TIC_TAC_TOE.models.Player;
import com.example.TIC_TAC_TOE.models.Symbol;

import java.util.ArrayList;
import java.util.List;

public class TicTacToeGame {

    private Board board;
    private List<Player> players;
    private int currentPlayerIndex;
    private List<WinningStrategy> winningStrategies;
    private List<GameListener> listeners;
    private boolean gameOver;

    public TicTacToeGame(Board board, List<Player> players) {
        this(board, players, 0, false);
    }

    public TicTacToeGame(Board board, List<Player> players,
                         int currentPlayerIndex, boolean gameOver) {
        this.board = board;
        this.players = players;
        this.currentPlayerIndex = currentPlayerIndex;
        this.gameOver = gameOver;

        this.listeners = new ArrayList<>();

        winningStrategies = new ArrayList<>();
        winningStrategies.add(new RowWinStrategy());
        winningStrategies.add(new ColumnWinStrategy());
        winningStrategies.add(new DiagonalWinStrategy());
    }

    public boolean makeMove(int row, int col) {
        if (gameOver) return false;

        Player currentPlayer = players.get(currentPlayerIndex);
        Symbol symbol = currentPlayer.getSymbol();

        if (!board.placeMark(row, col, symbol)) {
            return false;
        }

        for (GameListener listener : listeners) {
            listener.onMoveMade(currentPlayer, row, col);
        }

        for (WinningStrategy strategy : winningStrategies) {
            if (strategy.checkWin(board, row, col, symbol)) {
                gameOver = true;

                for (GameListener listener : listeners) {
                    listener.onGameWon(currentPlayer);
                }
                return true;
            }
        }

        if (board.isFull()) {
            gameOver = true;

            for (GameListener listener : listeners) {
                listener.onGameDraw();
            }
            return true;
        }

        currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
        return true;
    }

    public void addListener(GameListener listener) {
        listeners.add(listener);
    }

    public Player getCurrentPlayer() {
        return players.get(currentPlayerIndex);
    }

    public int getCurrentPlayerIndex() {
        return currentPlayerIndex;
    }

    public Board getBoard() {
        return board;
    }

    public boolean isGameOver() {

        return gameOver;
    }
}