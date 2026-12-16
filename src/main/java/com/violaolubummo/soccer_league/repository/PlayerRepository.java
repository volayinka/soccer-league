package com.violaolubummo.soccer_league.repository;

import com.violaolubummo.soccer_league.model.Player;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PlayerRepository extends JpaRepository<Player, Long> {

    // Spring Data reads this method name and writes the SQL for me:
    // find players whose heightInInches is between min and max, sorted by last name.
    List<Player> findByHeightInInchesBetweenOrderByLastNameAsc(int min, int max);

    // Players who aren't on any team yet, for the "add player" dropdown.
    List<Player> findByTeamIsNullOrderByLastNameAsc();
}