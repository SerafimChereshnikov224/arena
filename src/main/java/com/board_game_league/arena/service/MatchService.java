package com.board_game_league.arena.service;

import com.board_game_league.arena.domain.Deck;
import com.board_game_league.arena.domain.Match;
import com.board_game_league.arena.domain.Player;
import com.board_game_league.arena.domain.Tournament;
import com.board_game_league.arena.exception.MatchException;
import com.board_game_league.arena.exception.ResourceNotFoundException;
import com.board_game_league.arena.mapper.MatchMapper;
import com.board_game_league.arena.model.dto.MatchDTO;
import com.board_game_league.arena.model.req.CreateMatchRequest;
import com.board_game_league.arena.repo.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class MatchService {

    private final MatchRepository matchRepository;
    private final TournamentRepository tournamentRepository;
    private final PlayerRepository playerRepository;
    private final DeckRepository deckRepository;
    private final TournamentRegistrationRepository registrationRepository;
    private final MatchMapper matchMapper;

    @Transactional
    public MatchDTO commitMatch(CreateMatchRequest request) {
        Tournament tournament = null;
        if (request.getTournamentId() != null) {
            tournament = tournamentRepository.findById(request.getTournamentId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Tournament not found with id: " + request.getTournamentId()));

            if (tournament.getStatus() != Tournament.TournamentStatus.IN_PROGRESS) {
                throw new com.board_game_league.arena.exception.MatchException("Tournament is not in progress");
            }
        }

        if (request.getPlayer1Id().equals(request.getPlayer2Id())) {
            throw new com.board_game_league.arena.exception.MatchException("Player cannot play against themselves");
        }

        Player player1 = playerRepository.findById(request.getPlayer1Id())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Player 1 not found with id: " + request.getPlayer1Id()));

        Player player2 = playerRepository.findById(request.getPlayer2Id())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Player 2 not found with id: " + request.getPlayer2Id()));

        Deck player1Deck = deckRepository.findById(request.getPlayer1DeckId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Player 1 deck not found with id: " + request.getPlayer1DeckId()));

        Deck player2Deck = deckRepository.findById(request.getPlayer2DeckId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Player 2 deck not found with id: " + request.getPlayer2DeckId()));

        if (!player1Deck.getPlayer().getPlayerId().equals(request.getPlayer1Id())) {
            throw new com.board_game_league.arena.exception.MatchException("Deck does not belong to player 1");
        }

        if (!player2Deck.getPlayer().getPlayerId().equals(request.getPlayer2Id())) {
            throw new com.board_game_league.arena.exception.MatchException("Deck does not belong to player 2");
        }

        if (tournament != null) {
            boolean player1Registered = registrationRepository
                    .existsByTournamentIdAndPlayerId(
                            tournament.getTournamentId(), player1.getPlayerId());
            boolean player2Registered = registrationRepository
                    .existsByTournamentIdAndPlayerId(
                            tournament.getTournamentId(), player2.getPlayerId());

            if (!player1Registered || !player2Registered) {
                throw new MatchException("Both players must be registered for the tournament");
            }
        }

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

        return matchMapper.toResponse(match);
    }

    public List<MatchDTO> getAllMatchesByTournament(Integer tId) {
        return matchRepository.findAllMatchesByTournamentId(tId)
                .stream()
                .map(matchMapper::toResponse)
                .toList();
    }
}
