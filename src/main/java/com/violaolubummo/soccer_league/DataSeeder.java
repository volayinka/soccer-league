package com.violaolubummo.soccer_league;

import com.violaolubummo.soccer_league.model.Player;
import com.violaolubummo.soccer_league.model.Players;
import com.violaolubummo.soccer_league.model.Team;
import com.violaolubummo.soccer_league.repository.PlayerRepository;
import com.violaolubummo.soccer_league.repository.TeamRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

// @Component tells Spring to create this class automatically.
// CommandLineRunner means its run() method runs once, right after the app starts.
@Component
public class DataSeeder implements CommandLineRunner {

    private final PlayerRepository playerRepository;
    private final TeamRepository teamRepository;

    // Spring passes in the repositories for me (dependency injection).
    public DataSeeder(PlayerRepository playerRepository, TeamRepository teamRepository) {
        this.playerRepository = playerRepository;
        this.teamRepository = teamRepository;
    }

    @Override
    public void run(String... args) {
        // If players are already saved, stop, so the data is not added twice.
        if (playerRepository.count() > 0) {
            return;
        }

        // Save every Treehouse player into the PLAYER table.
        for (Player player : Players.load()) {
            playerRepository.save(player);
        }

        // The 20 clubs in the 2026–27 Premier League, in table order as of Dec 15, 2026.
        String[] teamNames = {
                "Arsenal", "Manchester City", "Brighton & Hove Albion", "Liverpool",
                "Brentford", "Hull City", "Leeds United", "Chelsea",
                "Aston Villa", "Newcastle United", "AFC Bournemouth", "Tottenham Hotspur",
                "Everton", "Nottingham Forest", "Coventry City", "Fulham",
                "Sunderland", "Ipswich Town", "Manchester United", "Crystal Palace"
        };

        // Save one youth team per club, with me as the coach.
        for (String teamName : teamNames) {
            teamRepository.save(new Team(teamName + " Juniors", "Coach Viola"));
        }
    }
}