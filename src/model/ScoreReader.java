package model;

import java.io.File;
import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class ScoreReader {
    
    private final File file = new File("C:\\DigitalCricketScoreboardDataFile\\scoreboard.data");

    public ScoreReader() {
    }
    
    public Scoreboard readScoreboardObject() {
        if (dataFileExists()) {
            try (FileInputStream fis = new FileInputStream(file);
                ObjectInputStream ois = new ObjectInputStream(fis);) {
                Scoreboard scoreboard = (Scoreboard) ois.readObject();
                return scoreboard;
            } catch (Exception e) {
            }
        }
        return null;
    }

    private boolean dataFileExists() {
        if (file.exists()) {
            if (file.isFile()) {
                return true;
            }
        }
        return false;
    }
}
