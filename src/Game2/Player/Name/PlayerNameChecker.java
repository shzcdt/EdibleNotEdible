package Game2.Player.Name;

import Game2.Player.UI.ConsolePlayerExceptionsUI;

public class PlayerNameChecker {
    final ConsolePlayerExceptionsUI consolePlayerExceptionsUI;
    private final boolean nameCorrect;
    final private boolean notCorrect = false;
    final private boolean correct = true;

    public boolean isNameCorrect() {
        return nameCorrect;
    }

    public PlayerNameChecker(String name, ConsolePlayerExceptionsUI consolePlayerExceptionsUI){
        this.consolePlayerExceptionsUI = consolePlayerExceptionsUI;
        if(name.isEmpty()){
            consolePlayerExceptionsUI.showNameExEmpty();
            nameCorrect = notCorrect;
        } else if(name.length() > 15){
            consolePlayerExceptionsUI.showNameExTooLong();
            nameCorrect = notCorrect;
        } else if(name.matches("\\d+")) {
            consolePlayerExceptionsUI.showNameExNotString();
            nameCorrect = notCorrect;
        } else {
            nameCorrect = correct;
        }
    }
}
