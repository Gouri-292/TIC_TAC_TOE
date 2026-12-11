package com.example.TIC_TAC_TOE.service;

import org.springframework.stereotype.Service;
import com.example.TIC_TAC_TOE.models.*;
import com.example.TIC_TAC_TOE.repository.GameRepository;
import com.example.TIC_TAC_TOE.repository.MoveRepository;
import com.example.TIC_TAC_TOE.repository.PlayerRepository;

import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;

//import static jdk.internal.org.jline.reader.impl.LineReaderImpl.CompletionType.List;
@Service
public class GameService {
    private final GameRepository gameRepository;
    private final PlayerRepository playerRepository;
    private final PlayerFactory playerFactory;
    private final MoveRepository moveRepository;
    private final Map<Long, TicTacToeGame> activeGames = new HashMap<>();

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

        Game savedGame = gameRepository.save(game);

        TicTacToeGame gameEngine = new TicTacToeGame(
                new Board(3), players
        );

        activeGames.put(savedGame.getId(), gameEngine);

        return savedGame;
    }

    public Game getGame(Long gameId) {
        return gameRepository.findById(gameId)
                .orElseThrow(() -> new RuntimeException("Game not found"));
    }

//    private Board rebuildBoard(Game game) {
//        Board board = new Board(3);
//
//        for (Move move : game.getMoves()) {
//            board.placeMark(
//                    move.getRow(),
//                    move.getCol(),
//                    move.getSymbol()
//            );
//        }
//
//        return board;
//    }

//    private TicTacToeGame restoreGame(Game game) {
//        Board board = rebuildBoard(game);
//
//        boolean gameOver = game.getStatus() != GameStatus.IN_PROGRESS;
//
//        return new TicTacToeGame(
//                board,
//                game.getPlayers(),
//                game.getCurrentPlayerIndex(),
//                gameOver
//        );
//    }

    public boolean makeMove(Long gameId, int row, int col) {

        TicTacToeGame gameEngine = activeGames.get(gameId);

        if (gameEngine == null) {
            throw new RuntimeException("Game not found or not active");
        }

        Player player = gameEngine.getCurrentPlayer();

        boolean accepted = gameEngine.makeMove(row, col);

        if (!accepted) {
            return false;
        }

        Game game = getGame(gameId);

        Move move = new Move(row, col, player.getSymbol());
        move.setGame(game);
        move.setPlayer(player);

        moveRepository.save(move);

        game.setCurrentPlayerIndex(gameEngine.getCurrentPlayerIndex());

        if (gameEngine.isGameOver()) {
            game.setStatus(
                    gameEngine.getBoard().isFull()
                            ? GameStatus.DRAW
                            : GameStatus.WON
            );
        }

        gameRepository.save(game);

        return true;
    }

}
