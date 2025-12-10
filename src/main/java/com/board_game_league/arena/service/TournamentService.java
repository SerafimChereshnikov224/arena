package com.board_game_league.arena.service;

import com.board_game_league.arena.domain.Deck;
import com.board_game_league.arena.domain.Player;
import com.board_game_league.arena.domain.Tournament;
import com.board_game_league.arena.domain.TournamentRegistration;
import com.board_game_league.arena.exception.ResourceNotFoundException;
import com.board_game_league.arena.exception.TournamentException;
import com.board_game_league.arena.mapper.TournamentMapper;
import com.board_game_league.arena.model.dto.TournamentDTO;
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
    private final TournamentMapper tournamentMapper;

    public List<TournamentDTO> getAllTournaments() {
        return tournamentRepository.findAll()
                .stream()
                .map(tournamentMapper::toResponse)
                .toList();
    }

    public List<TournamentDTO> getTournamentsByStatus(Tournament.TournamentStatus status) {
        return tournamentRepository.findByStatus(status)
                .stream()
                .map(tournamentMapper::toResponse)
                .toList();
    }

    public TournamentDTO getTournamentById(Integer tournamentId) {
        var ts =  tournamentRepository.findById(tournamentId)
                .orElseThrow(() -> new ResourceNotFoundException("Tournament not found with id: " + tournamentId));
        return tournamentMapper.toResponse(ts);
    }

    @Transactional
    public TournamentDTO createTournament(CreateTournamentRequest request) {
        if (tournamentRepository.existsByName(request.getName())) {
            throw new TournamentException("Cannot create a tournament with identical names");
        }

        Tournament tournament = Tournament.builder()
                .name(request.getName())
                .format(request.getFormat())
                .status(Tournament.TournamentStatus.ANNOUNCED)
                .maxPlayers(request.getMaxPlayers())
                .createdAt(LocalDateTime.now())
                .build();

        return tournamentMapper.toResponse(tournamentRepository.save(tournament));
    }
}