package com.survivor.backend.survivordb.repositories;

import com.survivor.backend.survivordb.models.SeasonAppearance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SeasonAppearanceRepository extends JpaRepository<SeasonAppearance,Long> {
    List<SeasonAppearance> findBySeasonIdOrderByFinalPlacementAsc(String seasonId);
    List<SeasonAppearance> findByContestantIdOrderBySeasonPremiereDate(Long contestantId);
}
