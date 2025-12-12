package com.board_game_league.arena.model.dto;

import com.board_game_league.arena.domain.Tournament;
import com.board_game_league.arena.domain.TournamentRegistration;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class TournamentDTO {

    private Integer tournamentId;

    private String name;

    private String format;

    private Tournament.TournamentStatus status;

    private Integer maxPlayers;

    private LocalDateTime createdAt;

    private LocalDateTime finishedAt;

    private List<TournamentRegistration> registrations;
}
