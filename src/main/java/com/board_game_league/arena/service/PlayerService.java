package com.board_game_league.arena.service;

import com.board_game_league.arena.domain.Player;
import com.board_game_league.arena.domain.TournamentRegistration;
import com.board_game_league.arena.exception.ResourceNotFoundException;
import com.board_game_league.arena.mapper.PlayerMapper;
import com.board_game_league.arena.model.dto.PlayerDTO;
import com.board_game_league.arena.model.req.CreatePlayerRequest;
import com.board_game_league.arena.model.req.UpdatePlayerRequest;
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
public class PlayerService {

    private final PlayerRepository playerRepository;
    private final TournamentRepository tournamentRepository;
    private final TournamentRegistrationRepository tournamentRegistrationRepository;
    private final PlayerMapper playerMapper;

    public List<PlayerDTO> getAllPlayers() {
        List<Player> players = playerRepository.findAll();
        return players.stream().map(playerMapper::toResponse).toList();
    }

    public List<PlayerDTO> getAllByTournamentId(Integer tId) {
        List<TournamentRegistration> tournamentRegistrations = tournamentRegistrationRepository
                .findByTournament(tournamentRepository.findById(tId).orElseThrow());
        return tournamentRegistrations.stream().map(TournamentRegistration::getPlayer)
                .distinct()
                .map(playerMapper::toResponse)
                .toList();
    }
}
