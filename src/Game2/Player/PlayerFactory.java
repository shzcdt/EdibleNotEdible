package Game2.Player;

import Game2.Player.Health.PlayerHealthCreator;
import Game2.Player.Name.PlayerNameCreator;
import Game2.Player.UI.ConsolePlayerExceptionsUI;
import Game2.Player.UI.ConsoleSystemUI;

import java.util.Scanner;

public class PlayerFactory {
    private final Player player;

    public Player getPlayer() {
        return player;
    }

    public PlayerFactory(Scanner scanner, ConsoleSystemUI consoleSystemUI, ConsolePlayerExceptionsUI consolePlayerExceptionsUI) {
        PlayerNameCreator playerNameCreator = new PlayerNameCreator(scanner, consoleSystemUI, consolePlayerExceptionsUI);
        PlayerHealthCreator playerHealthCreator = new PlayerHealthCreator(scanner, consoleSystemUI, consolePlayerExceptionsUI);

        String name = playerNameCreator.getName();
        int health = playerHealthCreator.getHealth();
        player = new Player(name, health);
    }
}
