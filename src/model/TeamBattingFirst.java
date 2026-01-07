package model;

import java.io.Serializable;

public class TeamBattingFirst extends Team implements Serializable {
    
    public TeamBattingFirst(String teamName, int score, int wickets, int overs) {
        super(teamName, score, wickets, overs);
    }   
}
