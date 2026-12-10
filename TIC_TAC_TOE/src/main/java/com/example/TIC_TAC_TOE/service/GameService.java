package com.example.TIC_TAC_TOE.service;

import com.example.TIC_TAC_TOE.models.Game;
import com.example.TIC_TAC_TOE.models.GameStatus;
import com.example.TIC_TAC_TOE.models.Player;
import com.example.TIC_TAC_TOE.models.Symbol;
import com.example.TIC_TAC_TOE.repository.GameRepository;
import com.example.TIC_TAC_TOE.repository.MoveRepository;
import com.example.TIC_TAC_TOE.repository.PlayerRepository;

import java.util.List;
import java.util.ArrayList;

import static jdk.internal.org.jline.reader.impl.LineReaderImpl.CompletionType.List;

public class GameService {
    private final GameRepository gameRepository;
    private final PlayerRepository playerRepository;
    private final PlayerFactory playerFactory;
    private final MoveRepository moveRepository;

    public GameService(GameRepository gameRepository,
                       PlayerRepository playerRepository,
                       PlayerFactory playerFactory, MoveRepository moveRepository) {
        this.gameRepository = gameRepository;
        this.playerRepository = playerRepository;
        this.playerFactory = playerFactory;
        this.moveRepository = moveRepository;
    }

    public Game createGame(String player1Name, String player2Name) {

        Player alice = playerFactory.createPlayer(player1Name, Symbol.X);
        Player bob = playerFactory.createPlayer(player2Name, Symbol.O);

        playerRepository.save(alice);
        playerRepository.save(bob);

        List<Player> players = List.of(alice, bob);

        Game game = new Game(GameStatus.IN_PROGRESS, 0, players);

        return gameRepository.save(game);
    }
}
