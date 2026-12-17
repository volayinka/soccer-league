// Tells Java the folder group of where the organized classes are stored
package com.violaolubummo.soccer_league.model;

// JPA tools that let Spring save Teams in the database.
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

// These imports bring in the Set interface and its HashSet implementation, used to hold the team's players without duplicates.
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

// I am creating a new type of thing called "Team" accessible from anywhere, hence the public class, to be used as a blueprint.
// @Entity tells Spring to save Team objects in the database, in a TEAM table.
@Entity
public class Team {

    // The most players a team can have. "static" means it belongs the Team class itself, not to each team,
    // and "final" means it can never change.
    public static final int MAX_PLAYERS = 11;

    // The team's unique row number in the database. @GeneratedValue means the database picks the number, so there is no setter.
    @Id
    @GeneratedValue
    private Long id;

    // The team's players. @OneToMany means one team has many players, and mappedBy= "team" means the link is stored
    // in the Player's "team" field. The set is created here so every team starts empty, and a Set does not allow duplicates.
    @OneToMany(mappedBy = "team")
    private Set<Player> players = new HashSet<>();

    // Two spots that hold text (String) for the team's name and coach. These are private because only code inside
    // the Team class should be allowed to touch these spots.
    private String teamName;
    private String coachName;

    // A no-arg constructor for JPA only. Spring uses it to create a blank Team, then fills in the spots from the database row.
    // "protected" stops my own code from creating blank teams by mistake.
    protected Team() {
    }

    // This is a constructor that runs when a new Team object is created, takes the values, and stores them in the spots created previously.
    // "this.teamName" refers to this specific Team's own spot, while "teamName" on the right is the value that was passed in.
    public Team(String teamName, String coachName) {
        this.teamName = teamName;
        this.coachName = coachName;
    }

    // Getter methods return the values of the private spots via the "return" keyword, since those spots cannot be accessed
    // directly from outside the class. There are no setters: players can only join a team through addPlayer().
    public Long getId() {
        return id;
    }

    public String getTeamName() {
        return teamName;
    }

    public String getCoachName() {
        return coachName;
    }

    // Collections gives a read-only view of the players.
    public Set<Player> getPlayers() {
        return Collections.unmodifiableSet(players);
    }

    // The only way to put a player on a team, so the 11-player rule can't be skipped.
    // If the team is already full, "throw" stops the method and reports an error, so the player is not added.
    // Otherwise, both sides are linked - the team lists the player, and the player knows its team.
    public void addPlayer(Player player) {
        if (players.size() >= MAX_PLAYERS) {
            throw new IllegalStateException(teamName + " is full (" + MAX_PLAYERS + " players max)");
        }
        players.add(player);
        player.setTeam(this);
    }

}