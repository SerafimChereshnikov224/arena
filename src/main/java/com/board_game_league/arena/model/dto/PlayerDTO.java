package com.board_game_league.arena.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class PlayerDTO {
    private Integer playerId;

    private String username;

    private String email;

    private Integer eloRating;

    private LocalDateTime registeredAt;
}
