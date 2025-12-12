package com.board_game_league.arena.model.dto;

import com.board_game_league.arena.domain.Deck;
import com.board_game_league.arena.domain.Player;
import com.board_game_league.arena.domain.Tournament;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;


@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class MatchDTO {

    private Integer matchId;

    private Integer tournamentId;

    private Integer player1Id;

    private Integer player2Id;

    private Integer winnerId;

    private Integer player1DeckId;

    private Integer player2DeckId;

    private Integer roundNumber;

    private Integer player1Score;

    private Integer player2Score;

    private String matchFormat;

    private LocalDateTime playedAt;

}
