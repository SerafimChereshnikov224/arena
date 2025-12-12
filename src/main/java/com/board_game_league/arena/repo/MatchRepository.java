package com.board_game_league.arena.repo;

import com.board_game_league.arena.domain.Match;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MatchRepository extends JpaRepository<Match, Integer> {

    @Query("SELECT m FROM Match m WHERE m.tournament.tournamentId = :tournamentId")
    List<Match> findAllMatchesByTournamentId(@Param("tournamentId") Integer tournamentId);
}