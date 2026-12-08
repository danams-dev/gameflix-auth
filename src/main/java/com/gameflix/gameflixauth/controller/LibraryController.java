
package com.gameflix.gameflixauth.controller;

import com.gameflix.gameflixauth.model.User;
import com.gameflix.gameflixauth.model.LibraryEntry;
import com.gameflix.gameflixauth.repository.UserRepository;
import com.gameflix.gameflixauth.repository.LibraryEntryRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/library")
public class LibraryController {

    private final UserRepository userRepository;
    private final LibraryEntryRepository libraryRepository;

    public LibraryController(UserRepository userRepository,
                             LibraryEntryRepository libraryRepository) {
        this.userRepository = userRepository;
        this.libraryRepository = libraryRepository;
    }

    @GetMapping
    public ResponseEntity<List<Long>> getLibrary(@AuthenticationPrincipal Jwt jwt) {
        return userRepository.findByEmail(jwt.getSubject())
                .map(user -> ResponseEntity.ok(
                        libraryRepository.findByUserUserId(user.getUserId())
                                .stream()
                                .map(LibraryEntry::getGameId)
                                .toList()
                ))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/{gameId}")
    public ResponseEntity<String> addGame(@AuthenticationPrincipal Jwt jwt,
                                          @PathVariable Long gameId) {
        return userRepository.findByEmail(jwt.getSubject())
                .map(user -> {
                    if (!"ACTIVE".equals(user.getSubscriptionStatus())) {
                        return ResponseEntity.status(403)
                                .body("A subscription is required to add games");
                    }

                    if (libraryRepository
                            .findByUserUserIdAndGameId(user.getUserId(), gameId)
                            .isPresent()) {
                        return ResponseEntity.ok("Game already in library");
                    }

                    libraryRepository.save(new LibraryEntry(user, gameId));
                    return ResponseEntity.ok("Game added to library");
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{gameId}")
    public ResponseEntity<String> removeGame(
            @AuthenticationPrincipal Jwt jwt,
            @PathVariable Long gameId) {

        return userRepository.findByEmail(jwt.getSubject())
                .map(user -> {
                    return libraryRepository
                            .findByUserUserIdAndGameId(user.getUserId(), gameId)
                            .map(entry -> {
                                libraryRepository.delete(entry);
                                return ResponseEntity.ok("Game removed from library");
                            })
                            .orElseGet(() -> ResponseEntity.notFound().build());
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
