package com.mtg.arena.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class TournamentException extends RuntimeException {
    public TournamentException(String message) {
        super(message);
    }
}