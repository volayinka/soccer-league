package com.violaolubummo.soccer_league.controller;

import com.violaolubummo.soccer_league.model.Player;
import com.violaolubummo.soccer_league.model.Team;
import com.violaolubummo.soccer_league.repository.PlayerRepository;
import com.violaolubummo.soccer_league.repository.TeamRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import java.util.List;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.flash;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

// Integration test: starts the whole app (Spring, database, controllers, pages)
// and sends requests to my endpoints, the same way a browser would.
@SpringBootTest
class EndpointIntegrationTest {

    @Autowired
    private WebApplicationContext context;

    @Autowired
    private TeamRepository teamRepository;

    @Autowired
    private PlayerRepository playerRepository;

    private MockMvc mockMvc;

    // Before each test, build a fake browser (MockMvc) connected to the real app.
    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.webAppContextSetup(context).build();
    }

    // User story 1: the Teams page loads and shows the seeded teams.
    @Test
    void teamsPageShowsSeededTeams() throws Exception {
        mockMvc.perform(get("/teams"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Arsenal Juniors")));
    }

    // Stretch goal: the Height Report page loads and lists players from the database.
    @Test
    void heightReportListsPlayers() throws Exception {
        mockMvc.perform(get("/height-report"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Kenny Lovins")));
    }

    // User stories 2 and 3: add 11 players through the endpoint, then the 12th is rejected
    // with a friendly message instead of a crash.
    @Test
    void addingTwelfthPlayerShowsFullMessage() throws Exception {
        Team team = teamRepository.save(new Team("Integration FC", "Coach Viola"));
        List<Player> available = playerRepository.findByTeamIsNullOrderByLastNameAsc();

        // Add 11 players through the real endpoint. Each one redirects back to the team page.
        for (int i = 0; i < Team.MAX_PLAYERS; i++) {
            mockMvc.perform(post("/teams/" + team.getId() + "/players")
                            .param("playerId", available.get(i).getId().toString()))
                    .andExpect(status().is3xxRedirection());
        }

        // The 12th player is rejected, and the friendly message is passed to the page.
        mockMvc.perform(post("/teams/" + team.getId() + "/players")
                        .param("playerId", available.get(11).getId().toString()))
                .andExpect(status().is3xxRedirection())
                .andExpect(flash().attribute("error", "Integration FC is full (11 players max)"));
    }
}