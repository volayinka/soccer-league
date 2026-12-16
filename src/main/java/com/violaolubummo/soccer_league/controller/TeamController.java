package com.violaolubummo.soccer_league.controller;

import com.violaolubummo.soccer_league.model.Player;
import com.violaolubummo.soccer_league.model.Team;
import com.violaolubummo.soccer_league.repository.PlayerRepository;
import com.violaolubummo.soccer_league.repository.TeamRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class TeamController {

    private final TeamRepository teamRepository;
    private final PlayerRepository playerRepository;

    // Spring passes in both repositories (dependency injection).
    public TeamController(TeamRepository teamRepository, PlayerRepository playerRepository) {
        this.teamRepository = teamRepository;
        this.playerRepository = playerRepository;
    }

    // User story 1 (view): show every team on the Teams page.
    @GetMapping("/teams")
    public String listTeams(Model model) {
        model.addAttribute("teams", teamRepository.findAll());
        return "teams";
    }

    // User story 1 (create): the form sends the new team name here.
    // After saving, redirect back to /teams so refreshing the page doesn't create the team twice.
    @PostMapping("/teams")
    public String createTeam(@RequestParam String teamName) {
        teamRepository.save(new Team(teamName, "Coach Viola"));
        return "redirect:/teams";
    }

    // User story 2 (view): show one team's roster and the players still available.
    // {id} in the URL becomes the id parameter, e.g. /teams/3.
    @GetMapping("/teams/{id}")
    public String showTeam(@PathVariable Long id, Model model) {
        Team team = teamRepository.findById(id).orElseThrow();
        model.addAttribute("team", team);
        model.addAttribute("availablePlayers", playerRepository.findByTeamIsNullOrderByLastNameAsc());
        return "team";
    }

    // User story 2 (add): put the chosen player on this team.
    // addPlayer() enforces the 11-player rule. The player is saved because
    // Player holds the link to its team in the database.
    @PostMapping("/teams/{id}/players")
    public String addPlayer(@PathVariable Long id, @RequestParam Long playerId) {
        Team team = teamRepository.findById(id).orElseThrow();
        Player player = playerRepository.findById(playerId).orElseThrow();
        team.addPlayer(player);
        playerRepository.save(player);
        return "redirect:/teams/" + id;
    }
}