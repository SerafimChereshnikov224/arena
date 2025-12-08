package com.board_game_league.arena.service;

import com.board_game_league.arena.domain.Deck;
import com.board_game_league.arena.domain.Match;
import com.board_game_league.arena.domain.Player;
import com.board_game_league.arena.domain.Tournament;
import com.board_game_league.arena.exception.MatchException;
import com.board_game_league.arena.exception.ResourceNotFoundException;
import com.board_game_league.arena.model.req.CreateMatchRequest;
import com.board_game_league.arena.repo.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class MatchService {

    private final MatchRepository matchRepository;
    private final TournamentRepository tournamentRepository;
    private final PlayerRepository playerRepository;
    private final DeckRepository deckRepository;
    private final TournamentRegistrationRepository registrationRepository;

    @Transactional
    public Match commitMatch(CreateMatchRequest request) {
        // Проверяем турнир (если указан)
        Tournament tournament = null;
        if (request.getTournamentId() != null) {
            tournament = tournamentRepository.findById(request.getTournamentId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Tournament not found with id: " + request.getTournamentId()));

            if (tournament.getStatus() != Tournament.TournamentStatus.IN_PROGRESS) {
                throw new com.board_game_league.arena.exception.MatchException("Tournament is not in progress");
            }
        }

        // Проверяем, что игроки разные
        if (request.getPlayer1Id().equals(request.getPlayer2Id())) {
            throw new com.board_game_league.arena.exception.MatchException("Player cannot play against themselves");
        }

        // Получаем игроков
        Player player1 = playerRepository.findById(request.getPlayer1Id())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Player 1 not found with id: " + request.getPlayer1Id()));

        Player player2 = playerRepository.findById(request.getPlayer2Id())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Player 2 not found with id: " + request.getPlayer2Id()));

        // Получаем колоды
        Deck player1Deck = deckRepository.findById(request.getPlayer1DeckId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Player 1 deck not found with id: " + request.getPlayer1DeckId()));

        Deck player2Deck = deckRepository.findById(request.getPlayer2DeckId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Player 2 deck not found with id: " + request.getPlayer2DeckId()));

        // Проверяем принадлежность колод игрокам
        if (!player1Deck.getPlayer().getPlayerId().equals(request.getPlayer1Id())) {
            throw new com.board_game_league.arena.exception.MatchException("Deck does not belong to player 1");
        }

        if (!player2Deck.getPlayer().getPlayerId().equals(request.getPlayer2Id())) {
            throw new com.board_game_league.arena.exception.MatchException("Deck does not belong to player 2");
        }

        // Если турнир указан, проверяем регистрации
        if (tournament != null) {
            boolean player1Registered = registrationRepository
                    .existsByTournamentTournamentIdAndPlayerPlayerId(
                            tournament.getTournamentId(), player1.getPlayerId());
            boolean player2Registered = registrationRepository
                    .existsByTournamentTournamentIdAndPlayerPlayerId(
                            tournament.getTournamentId(), player2.getPlayerId());

            if (!player1Registered || !player2Registered) {
                throw new MatchException("Both players must be registered for the tournament");
            }
        }

        // Создаем матч
        Match match = Match.builder()
                .tournament(tournament)
                .player1(player1)
                .player2(player2)
                .player1Deck(player1Deck)
                .player2Deck(player2Deck)
                .roundNumber(request.getRoundNumber())
                .matchFormat(request.getMatchFormat())
                .playedAt(LocalDateTime.now())
                .build();

        match = matchRepository.save(match);
        log.info("Match committed between {} and {}",
                player1.getUsername(), player2.getUsername());

        return match;
    }

    public Match getMatchById(Long matchId) {
        return matchRepository.findById(matchId)
                .orElseThrow(() -> new ResourceNotFoundException("Match not found with id: " + matchId));
    }
}
