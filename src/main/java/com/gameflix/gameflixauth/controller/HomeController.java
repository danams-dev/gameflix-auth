package com.gameflix.gameflixauth.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import com.gameflix.gameflixauth.repository.GameRepository;

import org.springframework.ui.Model;

@Controller
public class HomeController {

    private final GameRepository gameRepository;

    public HomeController(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/games")
    public String gamesPage(Model model) {
        model.addAttribute("games", gameRepository.findAll());
        return "games";
    }

    @GetMapping("/subscription")
    public String subscriptionPage() {
        return "subscription";
    }

    @GetMapping("/library")
    public String libraryPage() {
        return "library";
    }

    @GetMapping("/admin")
    public String adminPage() {
        return "admin";
    }
}
