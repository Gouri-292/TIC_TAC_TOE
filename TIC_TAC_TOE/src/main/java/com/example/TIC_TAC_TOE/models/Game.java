package com.example.TIC_TAC_TOE.models;

import jakarta.persistence.*;

@Entity
@Table(name = "games")
public class Game {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private GameStatus status;

    private int currentPlayerIndex;

    public Game() {
    }

    public Game(GameStatus status, int currentPlayerIndex) {
        this.status = status;
        this.currentPlayerIndex = currentPlayerIndex;
    }

    public Long getId() {
        return id;
    }

    public GameStatus getStatus() {
        return status;
    }

    public void setStatus(GameStatus status) {
        this.status = status;
    }

    public int getCurrentPlayerIndex() {
        return currentPlayerIndex;
    }

    public void setCurrentPlayerIndex(int currentPlayerIndex) {
        this.currentPlayerIndex = currentPlayerIndex;
    }

    @Override
    public String toString() {
        return "Game{id=" + id + ", status=" + status + "}";
    }
}