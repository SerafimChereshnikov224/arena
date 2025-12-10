package com.board_game_league.arena.domain;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tournament")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Tournament {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "tournament_id")
    private Integer tournamentId;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "format", nullable = false, length = 30)
    private String format;

    @Column(name = "status", nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    private TournamentStatus status;

    @Column(name = "max_players")
    private Integer maxPlayers;

    @Column(name = "created_at")
    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "finished_at")
    private LocalDateTime finishedAt;

    @OneToMany(mappedBy = "tournament", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @Builder.Default
    private List<TournamentRegistration> registrations = new ArrayList<>();

    public enum TournamentStatus {
        ANNOUNCED, REGISTRATION_OPEN, IN_PROGRESS, FINISHED
    }

    public Integer getTournamentId() {
        return tournamentId;
    }
}
