package com.violaolubummo.soccer_league.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

// Unit test: plain Java, no Spring and no database.
class TeamTest {

    @Test
    void addPlayerRejectsTwelfthPlayer() {
        Team team = new Team("Test FC", "Coach Viola");

        // Fill the team to the max (11 players), each with a different name.
        for (int i = 1; i <= Team.MAX_PLAYERS; i++) {
            team.addPlayer(new Player("Player", "Number" + i, 40, false));
        }

        // The 12th player must be rejected...
        assertThrows(IllegalStateException.class,
                () -> team.addPlayer(new Player("Extra", "Player", 40, false)));

        // ...and the roster must still be 11.
        assertEquals(Team.MAX_PLAYERS, team.getPlayers().size());
    }

    @Test
    void getPlayersIsReadOnly() {
        Team team = new Team("Test FC", "Coach Viola");

        // Adding through getPlayers() must fail, so addPlayer() stays the only way in.
        assertThrows(UnsupportedOperationException.class,
                () -> team.getPlayers().add(new Player("Sneaky", "Player", 40, false)));
    }
}