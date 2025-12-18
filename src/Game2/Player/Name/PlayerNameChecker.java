package Game2.Player;

import java.util.Scanner;

public class CheckPlayerName {
    private boolean nameCorrect;
    final private boolean notCorrect = false;
    final private boolean correct = true;

    public boolean isNameCorrect() {
        return nameCorrect;
    }

    public CheckPlayerName(String name){
        ConsolePlayerExceptionsUI consolePlayerExceptionsUI = new ConsolePlayerExceptionsUI();
        if(name.isEmpty()){
            consolePlayerExceptionsUI.showNameExEmpty();
            nameCorrect = notCorrect;
        } else if(name.length() > 15){
            consolePlayerExceptionsUI.showNameExTooLong();
            nameCorrect = notCorrect;
        } else {
            nameCorrect = correct;
        }
    }
}
