package com.board_game_league.arena.model.req;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class CreateDeckRequest {

    @NotBlank(message = "Deck name is required")
    private String name;

    private String archetype;
    private String colors;

    @NotBlank(message = "Deck type is required")
    private String deckType;

    @NotNull(message = "Card count is required")
    @Positive(message = "Card count must be positive")
    private Integer cardCount;

    private String commanderCard;
}