package com.violaolubummo.soccer_league.repository;

import com.violaolubummo.soccer_league.model.Team;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeamRepository extends JpaRepository<Team,Long> {
}
