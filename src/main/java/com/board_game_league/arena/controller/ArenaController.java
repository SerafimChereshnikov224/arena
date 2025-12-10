package com.board_game_league.arena.controller;

import com.board_game_league.arena.domain.*;
import com.board_game_league.arena.model.dto.MatchDTO;
import com.board_game_league.arena.model.dto.PlayerDTO;
import com.board_game_league.arena.model.dto.TournamentDTO;
import com.board_game_league.arena.model.req.*;
import com.board_game_league.arena.service.MatchService;
import com.board_game_league.arena.service.PlayerService;
import com.board_game_league.arena.service.TournamentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.naming.InsufficientResourcesException;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/arena")
@RequiredArgsConstructor
public class ArenaController {

    private final PlayerService playerService;
    private final TournamentService tournamentService;
    private final MatchService matchService;

    //
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Service is running");
    }

    //
    @GetMapping("/players")
    public ResponseEntity<List<PlayerDTO>> getAllPlayers() {
        List<PlayerDTO> players = playerService.getAllPlayers();
        return ResponseEntity.ok(players);
    }

    //
    @PostMapping("/tournaments")
    public ResponseEntity<TournamentDTO> createTournament(@Valid @RequestBody CreateTournamentRequest request) {
        return ResponseEntity.ok(tournamentService.createTournament(request));
    }

    //
    @GetMapping("/tournaments")
    public ResponseEntity<List<TournamentDTO>> getAllTournaments(
            @RequestParam(required = false) Tournament.TournamentStatus status) {
        List<TournamentDTO> tournaments;
        if (status != null) {
            tournaments = tournamentService.getTournamentsByStatus(status);
        } else {
            tournaments = tournamentService.getAllTournaments();
        }
        return ResponseEntity.ok(tournaments);
    }

    //
    @GetMapping("/tournaments/{tournamentId}")
    public ResponseEntity<TournamentDTO> getTournament(@PathVariable Integer tournamentId) {
        return ResponseEntity.ok(tournamentService.getTournamentById(tournamentId));
    }

    //
    @PostMapping("/matches")
    public ResponseEntity<MatchDTO> commitMatch(@Valid @RequestBody CreateMatchRequest request) {
        MatchDTO match = matchService.commitMatch(request);
        return ResponseEntity.ok(match);
    }

    //
    @GetMapping("/matches/{matchId}")
    public ResponseEntity<List<MatchDTO>> getAllMatchesByTournament(@PathVariable Integer tId) {
        return ResponseEntity.ok(matchService.getAllMatchesByTournament(tId));
    }

    //
    @GetMapping("/tournament/players")
    public ResponseEntity<List<PlayerDTO>> getAllPlayersByTournament(@PathVariable Integer tId) {
        return ResponseEntity.ok(playerService.getAllByTournamentId(tId));
    }
}