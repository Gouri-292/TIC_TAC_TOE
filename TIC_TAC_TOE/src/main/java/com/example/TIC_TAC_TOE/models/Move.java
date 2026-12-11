package com.example.TIC_TAC_TOE.models;

import jakarta.persistence.*;
import com.example.TIC_TAC_TOE.models.Game;

@Entity
@Table(name = "moves")
public class Move {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "move_row")
    private int row;

    @Column(name = "move_column")
    private int col;

    @Enumerated(EnumType.STRING)
    private Symbol symbol;

    public Move() {
    }

    public Move(int row, int col, Symbol symbol) {
        this.row = row;
        this.col = col;
        this.symbol = symbol;
    }

    public Long getId() {
        return id;
    }

    public int getRow() {
        return row;
    }

    public void setRow(int row) {
        this.row = row;
    }

    public int getCol() {
        return col;
    }

    public void setCol(int col) {
        this.col = col;
    }

    public Symbol getSymbol() {
        return symbol;
    }

    public void setSymbol(Symbol symbol) {
        this.symbol = symbol;
    }

    @Override
    public String toString() {
        return "Move{id=" + id + ", row=" + row +
                ", col=" + col + ", symbol=" + symbol + "}";
    }

    @ManyToOne
    @JoinColumn(name = "player_id", nullable = false)
    private Player player;

    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    @ManyToOne
    @JoinColumn(name = "game_id", nullable = false)
    private Game game;

    public void setGame(Game game) {
        this.game = game;
    }
}