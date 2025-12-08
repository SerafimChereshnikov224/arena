package com.board_game_league.arena.service;

import com.board_game_league.arena.domain.Deck;
import com.board_game_league.arena.domain.Player;
import com.board_game_league.arena.domain.Tournament;
import com.board_game_league.arena.domain.TournamentRegistration;
import com.board_game_league.arena.exception.ResourceNotFoundException;
import com.board_game_league.arena.model.req.CreateTournamentRequest;
import com.board_game_league.arena.model.req.TournamentRegistrationRequest;
import com.board_game_league.arena.repo.DeckRepository;
import com.board_game_league.arena.repo.PlayerRepository;
import com.board_game_league.arena.repo.TournamentRegistrationRepository;
import com.board_game_league.arena.repo.TournamentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TournamentService {

    private final TournamentRepository tournamentRepository;
    private final TournamentRegistrationRepository registrationRepository;
    private final PlayerRepository playerRepository;
    private final DeckRepository deckRepository;

    public List<Tournament> getAllTournaments() {
        return tournamentRepository.findAll();
    }

    public List<Tournament> getTournamentsByStatus(Tournament.TournamentStatus status) {
        return tournamentRepository.findByStatus(status);
    }

    public Tournament getTournamentById(Integer tournamentId) {
        return tournamentRepository.findById(tournamentId)
                .orElseThrow(() -> new ResourceNotFoundException("Tournament not found with id: " + tournamentId));
    }

    @Transactional
    public Tournament createTournament(CreateTournamentRequest request) {
        if (tournamentRepository.existsByName(request.getName())) {
            throw new com.mtg.arena.exception.TournamentException("Tournament with name '" + request.getName() + "' already exists");
        }

        Tournament tournament = Tournament.builder()
                .name(request.getName())
                .format(request.getFormat())
                .status(Tournament.TournamentStatus.ANNOUNCED)
                .maxPlayers(request.getMaxPlayers())
                .createdAt(LocalDateTime.now())
                .build();

        return tournamentRepository.save(tournament);
    }

    @Transactional
    public TournamentRegistration registerPlayer(Integer tournamentId, TournamentRegistrationRequest request) {
        Tournament tournament = getTournamentById(tournamentId);

        if (tournament.getStatus() != Tournament.TournamentStatus.REGISTRATION_OPEN) {
            throw new com.mtg.arena.exception.TournamentException("Tournament is not open for registration");
        }

        List<TournamentRegistration> currentRegistrations = registrationRepository
                .findByTournamentTournamentId(tournamentId);
        if (currentRegistrations.size() >= tournament.getMaxPlayers()) {
            throw new com.mtg.arena.exception.TournamentException("Tournament is full");
        }

        Player player = playerRepository.findById(request.getPlayerId())
                .orElseThrow(() -> new ResourceNotFoundException("Player not found with id: " + request.getPlayerId()));

        Deck deck = deckRepository.findById(request.getDeckId())
                .orElseThrow(() -> new ResourceNotFoundException("Deck not found with id: " + request.getDeckId()));

        if (!deck.getPlayer().getPlayerId().equals(request.getPlayerId())) {
            throw new com.mtg.arena.exception.TournamentException("Deck does not belong to the player");
        }

        if (registrationRepository.existsByTournamentTournamentIdAndPlayerPlayerId(tournamentId, request.getPlayerId())) {
            throw new com.mtg.arena.exception.TournamentException("Player already registered for this tournament");
        }

        TournamentRegistration registration = TournamentRegistration.builder()
                .tournament(tournament)
                .player(player)
                .deck(deck)
                .registeredAt(LocalDateTime.now())
                .build();

        return registrationRepository.save(registration);
    }

    public List<TournamentRegistration> getTournamentRegistrations(Integer tournamentId) {
        return registrationRepository.findByTournamentTournamentId(tournamentId);
    }
}