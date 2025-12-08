package com.board_game_league.arena.model.req;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class TournamentRegistrationRequest {

    @NotNull(message = "Player ID is required")
    private Integer playerId;

    @NotNull(message = "Deck ID is required")
    private Long deckId;
}