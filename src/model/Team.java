package model;

import java.io.Serializable;

public class Team implements Serializable {
    
    private String teamName;
    private int score;
    private int wickets;
    private int overs;

    public Team(String teamName, int score, int wickets, int overs) {
        this.teamName = teamName;
        this.score = score;
        this.wickets = wickets;
        this.overs = overs;
    }
    
    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public int getWickets() {
        return wickets;
    }

    public void setWickets(int wickets) {
        this.wickets = wickets;
    }

    public int getOvers() {
        return overs;
    }

    public void setOvers(int overs) {
        this.overs = overs;
    }
    
    
    
}
