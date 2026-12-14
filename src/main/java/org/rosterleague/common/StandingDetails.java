package org.rosterleague.common;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

public class StandingDetails implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    private final String leagueName;
    private final int place;
    private final String teamId;
    private final String teamName;
    private final int totalPoints;
    private final List<PlayerDetails> players;

    public StandingDetails(String leagueName, int place, String teamId, String teamName,
                           int totalPoints, List<PlayerDetails> players) {
        this.leagueName = leagueName;
        this.place = place;
        this.teamId = teamId;
        this.teamName = teamName;
        this.totalPoints = totalPoints;
        this.players = players;
    }

    public String getLeagueName() {
        return leagueName;
    }

    public int getPlace() {
        return place;
    }

    public String getTeamId() {
        return teamId;
    }

    public String getTeamName() {
        return teamName;
    }

    public int getTotalPoints() {
        return totalPoints;
    }

    public List<PlayerDetails> getPlayers() {
        return players;
    }
}
