package com.gameflix.gameflixauth.controller;

import com.gameflix.gameflixauth.entity.Game;
import com.gameflix.gameflixauth.repository.GameRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final GameRepository gameRepository;

    public AdminController(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    @PostMapping("/games")
    public ResponseEntity<String> addGame(@RequestBody Game game) {
        gameRepository.save(game);
        return ResponseEntity.ok("Game added to library successfully.");
    }
}
