package model;
import javax.swing.*;
import javax.swing.text.JTextComponent;

public class DisplayBoardValidator {
    
    public static boolean isPresent(JTextComponent textComponent, String name) {
        if (textComponent.getText().length() == 0) {
            showMessage(textComponent, name + " is required field.");
            textComponent.requestFocus();
            return false;
        }
        return true;    
    }

    private static void showMessage(JTextComponent textComponent, String string) {
        JOptionPane.showMessageDialog(textComponent, string, "Invalid Entry",
                JOptionPane.ERROR_MESSAGE);        
    }

    public static boolean isNotNull(Scoreboard scoreboard) {
        return scoreboard != null;
    }
}
