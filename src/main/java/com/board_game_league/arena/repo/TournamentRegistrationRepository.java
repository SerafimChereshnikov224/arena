package com.board_game_league.arena.repo;

import com.board_game_league.arena.domain.Tournament;
import com.board_game_league.arena.domain.TournamentRegistration;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TournamentRegistrationRepository extends JpaRepository<TournamentRegistration, Integer> {
    @Query("SELECT CASE WHEN COUNT(tr) > 0 THEN true ELSE false END FROM TournamentRegistration tr WHERE tr.tournament.tournamentId = :tournamentId AND tr.player.playerId = :playerId")
    boolean existsByTournamentIdAndPlayerId(@Param("tournamentId") Integer tournamentId, @Param("playerId") Integer playerId);

    @Query("SELECT tr FROM TournamentRegistration tr WHERE tr.tournament = :tournament")
    List<TournamentRegistration> findByTournament(@Param("tournament") Tournament tournament);
}
