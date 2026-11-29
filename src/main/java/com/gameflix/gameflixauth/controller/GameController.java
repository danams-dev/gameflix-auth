package com.gameflix.gameflixauth.controller;

import com.gameflix.gameflixauth.entity.Game;
import com.gameflix.gameflixauth.repository.GameRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class GameController {

    private final GameRepository gameRepository;

    public GameController(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    @GetMapping("/api/games")
    public List<Game> getGames() {
        return gameRepository.findAll();
    }
}