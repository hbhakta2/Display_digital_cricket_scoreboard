package model;

import java.io.Serializable;

public class Scoreboard implements Serializable {
    
    private TeamBattingFirst teamOne;
    private TeamBattingSecond teamTwo;
    
    public Scoreboard() {
        
    }

    public Scoreboard(TeamBattingFirst teamOne) {
        this.teamOne = teamOne;
    }

    public Scoreboard(TeamBattingSecond teamTwo) {
        this.teamTwo = teamTwo;
    }

    public Scoreboard(TeamBattingFirst teamOne, TeamBattingSecond teamTwo) {
        this.teamOne = teamOne;
        this.teamTwo = teamTwo;
    }

    public TeamBattingFirst getTeamOne() {
        return teamOne;
    }

    public void setTeamOne(TeamBattingFirst teamOne) {
        this.teamOne = teamOne;
    }

    public TeamBattingSecond getTeamTwo() {
        return teamTwo;
    }

    public void setTeamTwo(TeamBattingSecond teamTwo) {
        this.teamTwo = teamTwo;
    }

    @Override
    public String toString() {
        return "Scoreboard{" + "teamOne=" + teamOne + ", teamTwo=" + teamTwo + '}';
    }
    
    
}
