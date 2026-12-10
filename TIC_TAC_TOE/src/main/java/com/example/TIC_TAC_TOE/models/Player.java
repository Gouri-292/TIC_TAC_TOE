package com.example.TIC_TAC_TOE.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Player {
@Id
    private String name;
    private Symbol symbol;

    public Player() {
    }

    public Player(String name, Symbol symbol) {
        this.name = name;
        this.symbol = symbol;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Symbol getSymbol() {
        return symbol;
    }

    public void setSymbol(Symbol symbol) {
        this.symbol = symbol;
    }

    @Override
    public String toString() {
        return "Player{name='" + name + "', symbol=" + symbol + "}";
    }
}
