package com.board_game_league.arena.service;

import com.board_game_league.arena.domain.Player;
import com.board_game_league.arena.exception.ResourceNotFoundException;
import com.board_game_league.arena.model.req.CreatePlayerRequest;
import com.board_game_league.arena.model.req.UpdatePlayerRequest;
import com.board_game_league.arena.repo.PlayerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PlayerService {

    private final PlayerRepository playerRepository;

    public List<Player> getAllPlayers() {
        return playerRepository.findAll();
    }

    public Player getPlayerById(Integer playerId) {
        return playerRepository.findById(playerId)
                .orElseThrow(() -> new ResourceNotFoundException("Player not found with id: " + playerId));
    }

    @Transactional
    public Player createPlayer(CreatePlayerRequest request) {
        if (playerRepository.existsByUsername(request.getUsername())) {
            throw new com.mtg.arena.exception.PlayerException("Username '" + request.getUsername() + "' is already taken");
        }

        if (playerRepository.existsByEmail(request.getEmail())) {
            throw new com.mtg.arena.exception.PlayerException("Email '" + request.getEmail() + "' is already registered");
        }

        Player player = Player.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .eloRating(request.getEloRating())
                .registeredAt(LocalDateTime.now())
                .build();

        return playerRepository.save(player);
    }

    @Transactional
    public Player updatePlayer(Integer playerId, UpdatePlayerRequest request) {
        Player player = getPlayerById(playerId);

        if (request.getUsername() != null && !request.getUsername().equals(player.getUsername())) {
            if (playerRepository.existsByUsername(request.getUsername())) {
                throw new com.mtg.arena.exception.PlayerException("Username '" + request.getUsername() + "' is already taken");
            }
            player.setUsername(request.getUsername());
        }

        if (request.getEmail() != null && !request.getEmail().equals(player.getEmail())) {
            if (playerRepository.existsByEmail(request.getEmail())) {
                throw new com.mtg.arena.exception.PlayerException("Email '" + request.getEmail() + "' is already registered");
            }
            player.setEmail(request.getEmail());
        }

        if (request.getEloRating() != null) {
            player.setEloRating(request.getEloRating());
        }

        return playerRepository.save(player);
    }
}
