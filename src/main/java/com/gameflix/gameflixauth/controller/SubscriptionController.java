
package com.gameflix.gameflixauth.controller;

import com.gameflix.gameflixauth.model.User;
import com.gameflix.gameflixauth.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/subscription")
public class SubscriptionController {

    private final UserRepository userRepository;

    public SubscriptionController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping
    public ResponseEntity<String> getStatus(@AuthenticationPrincipal Jwt jwt) {
        return userRepository.findByEmail(jwt.getSubject())
                .map(user -> ResponseEntity.ok(user.getSubscriptionStatus()))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/activate")
    public ResponseEntity<String> activate(@AuthenticationPrincipal Jwt jwt) {
        return updateStatus(jwt, "ACTIVE");
    }

    @PostMapping("/cancel")
    public ResponseEntity<String> cancel(@AuthenticationPrincipal Jwt jwt) {
        return updateStatus(jwt, "INACTIVE");
    }

    private ResponseEntity<String> updateStatus(Jwt jwt, String status) {
        return userRepository.findByEmail(jwt.getSubject())
                .map(user -> {
                    user.setSubscriptionStatus(status);
                    userRepository.save(user);
                    return ResponseEntity.ok(status);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
