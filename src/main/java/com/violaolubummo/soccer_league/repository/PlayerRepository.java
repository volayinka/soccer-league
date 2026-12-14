package com.violaolubummo.soccer_league.repository;

import com.violaolubummo.soccer_league.model.Player;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlayerRepository extends JpaRepository<Player, Long> {

}
