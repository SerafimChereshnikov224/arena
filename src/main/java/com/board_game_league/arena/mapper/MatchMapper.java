package com.board_game_league.arena.mapper;

import com.board_game_league.arena.domain.Match;
import com.board_game_league.arena.model.dto.MatchDTO;
import org.springframework.stereotype.Component;


@Component
public class MatchMapper {

    public MatchDTO toResponse(Match match) {
        return MatchDTO.builder()
                .tournamentId(match.getTournament().getTournamentId())
                .player1Id(match.getPlayer1().getPlayerId())
                .player2Id(match.getPlayer2().getPlayerId())
                .player1DeckId(match.getPlayer1Deck().getDeckId())
                .player2DeckId(match.getPlayer2Deck().getDeckId())
                .roundNumber(match.getRoundNumber())
                .matchFormat(match.getMatchFormat())
                .playedAt(match.getPlayedAt())
                .build();
    }
}
