package com.violaolubummo.soccer_league.controller;

import com.violaolubummo.soccer_league.model.Team;
import com.violaolubummo.soccer_league.repository.TeamRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class TeamController {

    private final TeamRepository teamRepository;

    public TeamController(TeamRepository teamRepository) {
        this.teamRepository = teamRepository;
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
}