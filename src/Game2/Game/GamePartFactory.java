package Game2.Game;

import Game2.Game.UI.ConsoleGameUI;
import Game2.Interfaces.GameUI;
import Game2.Item.ItemFactory;
import Game2.Item.ItemService;
import Game2.Player.Player;
import Game2.Player.PlayerFactory;
import Game2.Player.UI.ConsolePlayerExceptionsUI;
import Game2.Player.UI.ConsoleSystemUI;
import java.util.Scanner;

public class GamePartFactory {
    private final Player player;
    private final ItemService itemService;
    private final GameUI gameUI;

    public Player getPlayer() {
        return player;
    }

    public ItemService getItemService() {
        return itemService;
    }

    public GameUI getGameUI() {
        return gameUI;
    }

    public GamePartFactory(Scanner scanner) {
        ConsolePlayerExceptionsUI consolePlayerExceptionsUI = new ConsolePlayerExceptionsUI();
        ConsoleSystemUI consoleSystemUI = new ConsoleSystemUI();

        PlayerFactory playerFactory = new PlayerFactory(scanner, consoleSystemUI, consolePlayerExceptionsUI);

        ItemFactory itemFactory = new ItemFactory();
        player = playerFactory.getPlayer();

        itemService = new ItemService(itemFactory.getItems());
        gameUI = new ConsoleGameUI(scanner);
    }
}
