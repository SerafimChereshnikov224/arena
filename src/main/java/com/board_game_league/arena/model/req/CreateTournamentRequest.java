package com.board_game_league.arena.model.req;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class CreateTournamentRequest {

    @NotBlank(message = "Tournament name is required")
    private String name;

    @NotBlank(message = "Format is required")
    private String format;

    @NotNull(message = "Max players is required")
    @Positive(message = "Max players must be positive")
    private Integer maxPlayers;
}