package controller;

import javax.swing.JButton;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import model.DisplayBoardValidator;
import model.ScoreReader;
import model.ScoreWriter;
import model.Scoreboard;
import model.TeamBattingFirst;
import model.TeamBattingSecond;

public class DisplayBoardController {
    
    public DisplayBoardController() {    
    }
    
    public Scoreboard readScoreFromFile() {
        ScoreReader scoreReader = new ScoreReader();
        return scoreReader.readScoreboardObject();
    }
    
    public boolean isValidData(JTextField teamOneTextField, String textLabelName) {
        return DisplayBoardValidator.isPresent(teamOneTextField, textLabelName);
    }

    public void disableSaveButton(JButton saveButton) {
        saveButton.setEnabled(false);
    }

    public void disableAllInputs(JTextField teamName, JSpinner runsSpinner, 
            JSpinner wktsSpinner, JSpinner oversSpinner) {
        teamName.setEditable(false);
        runsSpinner.setEnabled(false);
        wktsSpinner.setEnabled(false);
        oversSpinner.setEnabled(false);
    }

    public void disableAllInputs(JTextField teamName, JSpinner runsSpinner, 
            JSpinner wktsSpinner, JSpinner oversSpinner, JSpinner targetSpinner) {
        disableAllInputs(teamName, runsSpinner, wktsSpinner, oversSpinner);
        targetSpinner.setEnabled(false);
    }

    public void enableSaveButton(JButton saveButton) {
        saveButton.setEnabled(true);
    }

    public void enableAllInputs(JTextField teamName, JSpinner runsSpinner, 
            JSpinner wktsSpinner,JSpinner oversSpinner, JSpinner targetSpinner) {
        enableAllInputs(teamName, runsSpinner, wktsSpinner, oversSpinner);
        targetSpinner.setEnabled(true);
    }

    public void enableAllInputs(JTextField teamName, JSpinner runsSpinner, 
            JSpinner wktsSpinner,JSpinner oversSpinner) {
        teamName.setEditable(true);
        runsSpinner.setEnabled(true);
        wktsSpinner.setEnabled(true);
        oversSpinner.setEnabled(true);
    }

    public boolean writeScoreToFile(JTextField teamOneTextField,
            JSpinner teamOneRunsSpinner, JSpinner teamOneWktsSpinner,
            JSpinner teamOneOversSpinner, JTextField teamTwoTextField,
            JSpinner teamTwoRunsSpinner, JSpinner teamTwoWktsSpinner,
            JSpinner teamTwoOversSpinner, JSpinner teamTwoTargetSpinner) {
        TeamBattingFirst tbf = new TeamBattingFirst(teamOneTextField.getText(), 
                Integer.parseInt(teamOneRunsSpinner.getValue().toString()),
                Integer.parseInt(teamOneWktsSpinner.getValue().toString()),
                Integer.parseInt(teamOneOversSpinner.getValue().toString()));
        TeamBattingSecond tbs = new TeamBattingSecond(teamTwoTextField.getText(),
                Integer.parseInt(teamTwoRunsSpinner.getValue().toString()),
                Integer.parseInt(teamTwoWktsSpinner.getValue().toString()),
                Integer.parseInt(teamTwoOversSpinner.getValue().toString()),
                Integer.parseInt(teamTwoTargetSpinner.getValue().toString()));
        Scoreboard scoreboard = new Scoreboard(tbf, tbs);
        ScoreWriter scoreWriter = new ScoreWriter();
        return scoreWriter.writeScoreboardObject(scoreboard);
    }
}
