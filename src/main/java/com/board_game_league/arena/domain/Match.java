package com.board_game_league.arena.domain;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "match")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Match {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "match_id")
    private Integer matchId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tournament_id")
    private Tournament tournament;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "player1_id", nullable = false)
    private Player player1;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "player2_id", nullable = false)
    private Player player2;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "winner_id")
    private Player winner;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "player1_deck_id", nullable = false)
    private Deck player1Deck;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "player2_deck_id", nullable = false)
    private Deck player2Deck;

    @Column(name = "round_number", nullable = false)
    private Integer roundNumber;

    @Column(name = "player1_score")
    @Builder.Default
    private Integer player1Score = 0;

    @Column(name = "player2_score")
    @Builder.Default
    private Integer player2Score = 0;

    @Column(name = "match_format", length = 30)
    private String matchFormat;

    @Column(name = "played_at")
    private LocalDateTime playedAt;

    @PrePersist
    public void prePersist() {
        if (playedAt == null) {
            playedAt = LocalDateTime.now();
        }
    }
}
