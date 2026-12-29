package com.survivor.backend.survivordb.repositories;

import com.survivor.backend.survivordb.models.Season;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SeasonRepository extends JpaRepository<Season,String> {

}
