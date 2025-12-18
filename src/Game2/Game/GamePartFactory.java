package Game2;

import Game2.Enums.WordDictionary;
import Game2.Interfaces.GameUI;
import Game2.Player.Player;
import Game2.Player.PlayerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GamePartFactory {
    private Player player;
    private List<Item> items;
    private ItemService itemService;
    private GameUI gameUI;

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
        PlayerFactory playerFactory = new PlayerFactory(scanner);
        ItemFactory itemFactory = new ItemFactory();
        player = playerFactory.createPlayer();
        items = new ArrayList<>();
        for (WordDictionary word : WordDictionary.values()) {
            items.add(itemFactory.createWord(word));
        }
        itemService = new ItemService(items);
        gameUI = new ConsoleGameUI(scanner);
    }
}
