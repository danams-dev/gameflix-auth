package com.gameflix.gameflixauth.model;

import jakarta.persistence.*;

@Entity
@Table(name = "library_entries",
        uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "game_id"}))

public class LibraryEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "game_id", nullable = false)
    private Long gameId;

    public LibraryEntry() {
    }

    public LibraryEntry(User user, Long gameId) {
        this.user = user;
        this.gameId = gameId;
    }

    public Long getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public Long getGameId() {
        return gameId;
    }
}
