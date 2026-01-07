package model;

import java.io.Serializable;

public class TeamBattingSecond extends Team implements Serializable {
    
    private int target;
    
    public TeamBattingSecond(String teamName, int score, int wickets, int overs, int target) {
        super(teamName, score, wickets, overs);
        setTarget(target);
    }

    public int getTarget() {
        return this.target;
    }

    public void setTarget(int target) {
        this.target = target;
    }
    
    
}
