package Game2.Player.Name;

import Game2.Player.UI.ConsolePlayerExceptionsUI;
import Game2.Player.UI.ConsoleSystemUI;

import java.util.Scanner;

public class PlayerNameCreator {
    final private boolean notCorrect = false;
    final private boolean correct = true;

    final ConsoleSystemUI consoleSystemUI;
    final Scanner scanner;
    private boolean nameCorrect = notCorrect;
    private final String name;

    public String getName() {
        return name;
    }

    public PlayerNameCreator(Scanner scanner, ConsoleSystemUI consoleSystemUI, ConsolePlayerExceptionsUI consolePlayerExceptionsUI) {
        this.scanner = scanner;
        PlayerNameChecker playerNameChecker;
        this.consoleSystemUI = consoleSystemUI;
        String name = "";


        while(nameCorrect != correct){
            consoleSystemUI.writeNameMess();

            name = scanner.nextLine().trim();


            playerNameChecker = new PlayerNameChecker(name, consolePlayerExceptionsUI);
            nameCorrect = playerNameChecker.isNameCorrect();
        }
        this.name = name;
    }
}
