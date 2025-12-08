package com.board_game_league.arena.repo;

import com.board_game_league.arena.domain.Deck;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DeckRepository extends JpaRepository<Deck, Long> {
    List<Deck> findByPlayerPlayerId(Integer playerId);
    boolean existsByPlayerPlayerIdAndName(Integer playerId, String name);
}