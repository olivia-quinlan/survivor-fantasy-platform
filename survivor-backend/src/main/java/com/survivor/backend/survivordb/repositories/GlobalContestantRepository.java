package com.survivor.backend.survivordb.repositories;

import com.survivor.backend.survivordb.models.GlobalContestant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GlobalContestantRepository extends JpaRepository<GlobalContestant, Long> {
}
