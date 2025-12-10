package com.board_game_league.arena.mapper;

import com.board_game_league.arena.domain.Tournament;
import com.board_game_league.arena.model.dto.TournamentDTO;
import org.springframework.stereotype.Component;

@Component
public class TournamentMapper {

    public TournamentDTO toResponse(Tournament tournament) {
        return TournamentDTO.builder()
                .tournamentId(tournament.getTournamentId())
                .status(tournament.getStatus())
                .createdAt(tournament.getCreatedAt())
                .finishedAt(tournament.getFinishedAt())
                .format(tournament.getFormat())
                .maxPlayers(tournament.getMaxPlayers())
                .name(tournament.getName())
                .build();
    }
}
