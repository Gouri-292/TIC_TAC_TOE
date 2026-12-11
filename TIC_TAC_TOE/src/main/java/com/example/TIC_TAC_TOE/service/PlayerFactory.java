package com.example.TIC_TAC_TOE.service;

import com.example.TIC_TAC_TOE.models.Player;
import com.example.TIC_TAC_TOE.models.Symbol;
import org.springframework.stereotype.Component;

@Component
public class PlayerFactory {

    public Player createPlayer(String name, Symbol symbolText) {
        Symbol symbol;
        if (symbolText.equals("X")) {
            symbol = Symbol.X;
        } else if (symbolText.equals("O")) {
            symbol = Symbol.O;
        } else {
            throw new IllegalArgumentException("Unknown symbol: " + symbolText); // anything else is invalid
        }
        return new Player(name, symbol);
    }
//    public Player createPlayer(String name, Symbol symbol) {
//        if (symbol == null) {
//            throw new IllegalArgumentException("Symbol cannot be null");
//        }
//
//        return new Player(name, symbol);
 //   }
}
