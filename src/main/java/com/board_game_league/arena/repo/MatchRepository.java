package com.board_game_league.arena.repo;

import com.board_game_league.arena.domain.Match;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MatchRepository extends JpaRepository<Match, Integer> {

    List<Match> findAllMatchesByTournamentId(Integer tId);
}