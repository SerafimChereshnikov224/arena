package com.board_game_league.arena.controller;

import com.board_game_league.arena.domain.*;
import com.board_game_league.arena.model.req.*;
import com.board_game_league.arena.service.DeckService;
import com.board_game_league.arena.service.MatchService;
import com.board_game_league.arena.service.PlayerService;
import com.board_game_league.arena.service.TournamentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/arena")
@RequiredArgsConstructor
public class ArenaController {

    private final PlayerService playerService;
    private final DeckService deckService;
    private final TournamentService tournamentService;
    private final MatchService matchService;

    // 1. Создание профиля игрока
    @PostMapping("/players")
    public ResponseEntity<Player> createPlayer(@Valid @RequestBody CreatePlayerRequest request) {
        Player player = playerService.createPlayer(request);
        return ResponseEntity
                .created(URI.create("/api/v1/arena/players/" + player.getPlayerId()))
                .body(player);
    }

    // 2. Получение профиля игрока
    @GetMapping("/players/{playerId}")
    public ResponseEntity<Player> getPlayer(@PathVariable Integer playerId) {
        Player player = playerService.getPlayerById(playerId);
        return ResponseEntity.ok(player);
    }

    // 3. Редактирование профиля игрока
    @PutMapping("/players/{playerId}")
    public ResponseEntity<Player> updatePlayer(
            @PathVariable Integer playerId,
            @Valid @RequestBody UpdatePlayerRequest request) {
        Player player = playerService.updatePlayer(playerId, request);
        return ResponseEntity.ok(player);
    }

    // 4. Получение списка всех игроков
    @GetMapping("/players")
    public ResponseEntity<List<Player>> getAllPlayers() {
        List<Player> players = playerService.getAllPlayers();
        return ResponseEntity.ok(players);
    }

    // 5. Создание колоды
    @PostMapping("/players/{playerId}/decks")
    public ResponseEntity<Deck> createDeck(
            @PathVariable Integer playerId,
            @Valid @RequestBody CreateDeckRequest request) {
        Deck deck = deckService.createDeck(playerId, request);
        return ResponseEntity
                .created(URI.create("/api/v1/arena/decks/" + deck.getDeckId()))
                .body(deck);
    }

    // 6. Получение колоды по ID
    @GetMapping("/decks/{deckId}")
    public ResponseEntity<Deck> getDeck(@PathVariable Long deckId) {
        Deck deck = deckService.getDeckById(deckId);
        return ResponseEntity.ok(deck);
    }

    // 7. Получение списка колод игрока
    @GetMapping("/players/{playerId}/decks")
    public ResponseEntity<List<Deck>> getPlayerDecks(@PathVariable Integer playerId) {
        List<Deck> decks = deckService.getPlayerDecks(playerId);
        return ResponseEntity.ok(decks);
    }

    // 8. Создание турнира
    @PostMapping("/tournaments")
    public ResponseEntity<Tournament> createTournament(@Valid @RequestBody CreateTournamentRequest request) {
        Tournament tournament = tournamentService.createTournament(request);
        return ResponseEntity
                .created(URI.create("/api/v1/arena/tournaments/" + tournament.getTournamentId()))
                .body(tournament);
    }

    // 9. Получение списка турниров
    @GetMapping("/tournaments")
    public ResponseEntity<List<Tournament>> getAllTournaments(
            @RequestParam(required = false) Tournament.TournamentStatus status) {
        List<Tournament> tournaments;
        if (status != null) {
            tournaments = tournamentService.getTournamentsByStatus(status);
        } else {
            tournaments = tournamentService.getAllTournaments();
        }
        return ResponseEntity.ok(tournaments);
    }

    // 10. Получение турнира по ID
    @GetMapping("/tournaments/{tournamentId}")
    public ResponseEntity<Tournament> getTournament(@PathVariable Integer tournamentId) {
        Tournament tournament = tournamentService.getTournamentById(tournamentId);
        return ResponseEntity.ok(tournament);
    }

    // 11. Регистрация игрока на турнир с колодой
    @PostMapping("/tournaments/{tournamentId}/register")
    public ResponseEntity<TournamentRegistration> registerPlayer(
            @PathVariable Integer tournamentId,
            @Valid @RequestBody TournamentRegistrationRequest request) {
        TournamentRegistration registration = tournamentService.registerPlayer(tournamentId, request);
        return ResponseEntity.ok(registration);
    }

    // 12. Получение списка регистраций на турнир
    @GetMapping("/tournaments/{tournamentId}/registrations")
    public ResponseEntity<List<TournamentRegistration>> getTournamentRegistrations(
            @PathVariable Integer tournamentId) {
        List<TournamentRegistration> registrations = tournamentService.getTournamentRegistrations(tournamentId);
        return ResponseEntity.ok(registrations);
    }

    // 13. Создание матча (commit match)
    @PostMapping("/matches")
    public ResponseEntity<Match> commitMatch(@Valid @RequestBody CreateMatchRequest request) {
        Match match = matchService.commitMatch(request);
        return ResponseEntity
                .created(URI.create("/api/v1/arena/matches/" + match.getMatchId()))
                .body(match);
    }

    // 14. Получение матча по ID
    @GetMapping("/matches/{matchId}")
    public ResponseEntity<Match> getMatch(@PathVariable Long matchId) {
        Match match = matchService.getMatchById(matchId);
        return ResponseEntity.ok(match);
    }
}