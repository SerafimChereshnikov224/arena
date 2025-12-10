package com.board_game_league.arena.model.dto;

import com.board_game_league.arena.domain.Deck;
import com.board_game_league.arena.domain.Player;
import com.board_game_league.arena.domain.Tournament;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;


@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MatchDTO {

    private Integer matchId;

    private Tournament tournament;

    private Player player1;

    private Player player2;

    private Player winner;

    private Deck player1Deck;

    private Deck player2Deck;

    private Integer roundNumber;

    private Integer player1Score;

    private Integer player2Score;

    private String matchFormat;

    private LocalDateTime playedAt;

}
