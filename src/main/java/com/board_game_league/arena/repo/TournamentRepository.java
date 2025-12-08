package com.board_game_league.arena.repo;

import com.board_game_league.arena.domain.Tournament;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TournamentRepository extends JpaRepository<Tournament, Integer> {
    List<Tournament> findByStatus(Tournament.TournamentStatus status);
    boolean existsByName(String name);
}
