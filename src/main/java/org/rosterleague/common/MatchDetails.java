package org.rosterleague.common;

import java.io.Serial;
import java.io.Serializable;

public class MatchDetails implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    private final String leagueName;
    private final String teamAId;
    private final String teamAName;
    private final String teamBId;
    private final String teamBName;
    private final int scoreA;
    private final int scoreB;
    private final int pointsA;
    private final int pointsB;

    public MatchDetails(String leagueName, String teamAId, String teamAName,
                        String teamBId, String teamBName,
                        int scoreA, int scoreB, int pointsA, int pointsB) {
        this.leagueName = leagueName;
        this.teamAId = teamAId;
        this.teamAName = teamAName;
        this.teamBId = teamBId;
        this.teamBName = teamBName;
        this.scoreA = scoreA;
        this.scoreB = scoreB;
        this.pointsA = pointsA;
        this.pointsB = pointsB;
    }

    public String getLeagueName() {
        return leagueName;
    }

    public String getTeamAId() {
        return teamAId;
    }

    public String getTeamAName() {
        return teamAName;
    }

    public String getTeamBId() {
        return teamBId;
    }

    public String getTeamBName() {
        return teamBName;
    }

    public int getScoreA() {
        return scoreA;
    }

    public int getScoreB() {
        return scoreB;
    }

    public int getPointsA() {
        return pointsA;
    }

    public int getPointsB() {
        return pointsB;
    }

    @Override
    public String toString() {
        return "\"" + teamAName + "\":" + pointsA + " - \"" + teamBName + "\":" + pointsB + " - match:" + scoreA + "-" + scoreB;
    }
}
