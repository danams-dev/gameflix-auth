package com.gameflix.gameflixauth.repository;

import com.gameflix.gameflixauth.entity.Game;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GameRepository extends JpaRepository<Game, Long>
{
}
