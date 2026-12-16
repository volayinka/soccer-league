package com.violaolubummo.soccer_league.controller;

import com.violaolubummo.soccer_league.model.Player;
import com.violaolubummo.soccer_league.repository.PlayerRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

// @Controller tells Spring this class handles web pages.
@Controller
public class HeightReportController {

    private final PlayerRepository playerRepository;

    public HeightReportController(PlayerRepository playerRepository) {
        this.playerRepository = playerRepository;
    }

    // When the browser visits /height-report, this method runs.
    @GetMapping("/height-report")
    public String heightReport(Model model) {
        // LinkedHashMap keeps the ranges in the order I add them.
        Map<String, List<Player>> report = new LinkedHashMap<>();
        report.put("35–40 inches", playerRepository.findByHeightInInchesBetweenOrderByLastNameAsc(35, 40));
        report.put("41–46 inches", playerRepository.findByHeightInInchesBetweenOrderByLastNameAsc(41, 46));
        report.put("47–50 inches", playerRepository.findByHeightInInchesBetweenOrderByLastNameAsc(47, 50));

        // Hand the report to the page, then show height-report.html.
        model.addAttribute("report", report);
        return "height-report";
    }
}