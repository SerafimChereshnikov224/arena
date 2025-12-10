package com.board_game_league.arena.model.req;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateMatchRequest {

    private Integer tournamentId;

    @NotNull(message = "Player 1 ID is required")
    private Integer player1Id;

    @NotNull(message = "Player 2 ID is required")
    private Integer player2Id;

    @NotNull(message = "Player 1 deck ID is required")
    private Integer player1DeckId;

    @NotNull(message = "Player 2 deck ID is required")
    private Integer player2DeckId;

    @NotNull(message = "Round number is required")
    private Integer roundNumber;

    private String matchFormat = "BO3";
}
