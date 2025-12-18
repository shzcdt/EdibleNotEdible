package Game2.Player.Health;

import Game2.Player.UI.ConsolePlayerExceptionsUI;
import Game2.Player.UI.ConsoleSystemUI;

import java.util.Scanner;

public class PlayerHealthCreator {
    final private boolean notCorrect = false;
    final private boolean correct = true;
    final ConsoleSystemUI consoleSystemUI;
    final Scanner scanner;
    private final int health;

    public int getHealth() {
        return health;
    }

    public PlayerHealthCreator(Scanner scanner, ConsoleSystemUI consoleSystemUI, ConsolePlayerExceptionsUI consolePlayerExceptionsUI){
        this.scanner = scanner;
        PlayerHealthChecker playerHealthChecker;
        this.consoleSystemUI = consoleSystemUI;
        boolean healthCorrect = notCorrect;
        int health = 0;

        while(healthCorrect != correct){
            consoleSystemUI.writeHealthMess();
            if(!scanner.hasNextLine()){
                consolePlayerExceptionsUI.showHealthExNotNumber();
                scanner.nextLine();
                continue;
            }

            String input = scanner.nextLine().trim();

            try {
                health = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                consolePlayerExceptionsUI.showHealthExNotNumber();
                continue;
            }

            playerHealthChecker = new PlayerHealthChecker(health, consolePlayerExceptionsUI);
            healthCorrect = playerHealthChecker.isHealthCorrect();
        }
        this.health = health;
    }
}
