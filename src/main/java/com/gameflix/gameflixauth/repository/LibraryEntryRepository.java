
package com.gameflix.gameflixauth.repository;

import com.gameflix.gameflixauth.model.LibraryEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface LibraryEntryRepository extends JpaRepository<LibraryEntry, Long> {

    List<LibraryEntry> findByUserUserId(Long userId);

    Optional<LibraryEntry> findByUserUserIdAndGameId(Long userId, Long gameId);
}
