package com.board_game_league.arena.service;

import com.board_game_league.arena.domain.Deck;
import com.board_game_league.arena.domain.Player;
import com.board_game_league.arena.exception.ResourceNotFoundException;
import com.board_game_league.arena.model.req.CreateDeckRequest;
import com.board_game_league.arena.repo.DeckRepository;
import com.board_game_league.arena.repo.PlayerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DeckService {

    private final DeckRepository deckRepository;
    private final PlayerRepository playerRepository;

    public List<Deck> getPlayerDecks(Integer playerId) {
        if (!playerRepository.existsById(playerId)) {
            throw new ResourceNotFoundException("Player not found with id: " + playerId);
        }
        return deckRepository.findByPlayerPlayerId(playerId);
    }

    public Deck getDeckById(Long deckId) {
        return deckRepository.findById(deckId)
                .orElseThrow(() -> new ResourceNotFoundException("Deck not found with id: " + deckId));
    }

    @Transactional
    public Deck createDeck(Integer playerId, CreateDeckRequest request) {
        Player player = playerRepository.findById(playerId)
                .orElseThrow(() -> new ResourceNotFoundException("Player not found with id: " + playerId));

        if (deckRepository.existsByPlayerPlayerIdAndName(playerId, request.getName())) {
            throw new com.mtg.arena.exception.DeckException("Player already has a deck with name: " + request.getName());
        }

        Deck deck = Deck.builder()
                .player(player)
                .name(request.getName())
                .archetype(request.getArchetype())
                .colors(request.getColors())
                .deckType(request.getDeckType())
                .cardCount(request.getCardCount())
                .commanderCard(request.getCommanderCard())
                .createdAt(LocalDateTime.now())
                .build();

        return deckRepository.save(deck);
    }
}