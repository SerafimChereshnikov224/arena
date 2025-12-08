package com.board_game_league.arena.domain;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "deck")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Deck {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "deck_id")
    private Integer deckId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "player_id", nullable = false)
    private Player player;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "archetype", length = 30)
    private String archetype;

    @Column(name = "colors", length = 10)
    private String colors;

    @Column(name = "deck_type", length = 20)
    private String deckType;

    @Column(name = "card_count")
    private Integer cardCount;

    @Column(name = "commander_card", length = 100)
    private String commanderCard;

    @Column(name = "created_at")
    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();
}