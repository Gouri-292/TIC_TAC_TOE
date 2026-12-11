
package com.example.TIC_TAC_TOE.controller;

import com.example.TIC_TAC_TOE.models.Game;
import com.example.TIC_TAC_TOE.service.GameService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/games")
public class GameController {

    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @PostMapping
    public Game createGame(@RequestBody CreateGameRequest request) {
        return gameService.createGame(
                request.player1Name(),
                request.player2Name()
        );
    }

    @GetMapping("/{gameId}")
    public Game getGame(@PathVariable Long gameId) {
        return gameService.getGame(gameId);
    }

    @PostMapping("/{gameId}/moves")
    public boolean makeMove(
            @PathVariable Long gameId,
            @RequestBody MoveRequest request
    ) {
        return gameService.makeMove(
                gameId,
                request.row(),
                request.col()
        );
    }

    public record CreateGameRequest(
            String player1Name,
            String player2Name
    ) {}

    public record MoveRequest(int row, int col) {}
}
