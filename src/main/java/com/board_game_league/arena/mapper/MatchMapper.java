package com.board_game_league.arena.mapper;

import com.board_game_league.arena.domain.Match;
import com.board_game_league.arena.model.dto.MatchDTO;
import org.springframework.stereotype.Component;


@Component
public class MatchMapper {

    public MatchDTO toResponse(Match match) {
        return MatchDTO.builder()
                .tournament(match.getTournament())
                .player1(match.getPlayer1())
                .player2(match.getPlayer2())
                .player1Deck(match.getPlayer1Deck())
                .player2Deck(match.getPlayer2Deck())
                .roundNumber(match.getRoundNumber())
                .matchFormat(match.getMatchFormat())
                .playedAt(match.getPlayedAt())
                .build();
    }
}
