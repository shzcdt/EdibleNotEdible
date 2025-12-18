package Game2.Player.Health;

import Game2.Player.UI.ConsolePlayerExceptionsUI;

public class PlayerHealthChecker {
    final ConsolePlayerExceptionsUI consolePlayerExceptionsUI;
    private final boolean healthCorrect;

    public boolean isHealthCorrect() {
        return healthCorrect;
    }

    public PlayerHealthChecker(int health, ConsolePlayerExceptionsUI consolePlayerExceptionsUI){
        this.consolePlayerExceptionsUI = consolePlayerExceptionsUI;

        if (health <= 0 || health > 100) {
            consolePlayerExceptionsUI.showHealthExCorrectNumber();
            boolean notCorrect = false;
            healthCorrect = notCorrect;
        }else {
            boolean correct = true;
            healthCorrect = correct;
        }
    }
}
