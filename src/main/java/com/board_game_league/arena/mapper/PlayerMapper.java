package com.board_game_league.arena.mapper;

import com.board_game_league.arena.domain.Player;
import com.board_game_league.arena.model.dto.PlayerDTO;
import org.springframework.stereotype.Component;

@Component
public class PlayerMapper {

    public PlayerDTO toResponse(Player player) {
        return PlayerDTO.builder()
                .playerId(player.getPlayerId())
                .username(player.getUsername())
                .email(player.getEmail())
                .eloRating(player.getEloRating())
                .registeredAt(player.getRegisteredAt())
                .build();
    }
}
