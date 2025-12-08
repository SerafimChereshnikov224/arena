package com.board_game_league.arena.repo;

import com.board_game_league.arena.domain.TournamentRegistration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TournamentRegistrationRepository extends JpaRepository<TournamentRegistration, Integer> {
    Optional<TournamentRegistration> findByTournamentTournamentIdAndPlayerPlayerId(Long tournamentId, Long playerId);
    List<TournamentRegistration> findByTournamentTournamentId(Integer tournamentId);
    boolean existsByTournamentTournamentIdAndPlayerPlayerId(Integer tournamentId, Integer playerId);
}
