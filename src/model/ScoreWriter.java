package model;

import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class ScoreWriter {

    private final File file = new File("C:\\DigitalCricketScoreboardDataFile\\scoreboard.data");

    public ScoreWriter() {
    }
    
    public boolean writeScoreboardObject(Scoreboard scoreboard) {
        try (FileOutputStream fos = new FileOutputStream(file);
            ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            oos.writeObject(scoreboard);
            return true;
        } catch (Exception e) {
        }
        
        return false;
    }
}
