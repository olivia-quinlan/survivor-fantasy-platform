package com.survivor.backend.survivordb.repositories;

import com.survivor.backend.survivordb.models.ContestantTribeHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ContestantTribeHistoryRepository extends JpaRepository<ContestantTribeHistory,Long> {
    List<ContestantTribeHistory> findByAppearanceIdOrderByPhaseOrderAsc(Long appearanceId);
    boolean existsByTribeIdAndTribeStatus(Long tribeId,String tribeStatus);
}
