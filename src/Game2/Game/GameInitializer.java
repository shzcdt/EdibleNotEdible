package Game2;

import Game2.Interfaces.GameUI;

import java.util.Scanner;

public class GameInitializer {
    final GamePartFactory gamePartFactory;

    public GameInitializer(GamePartFactory gamePartFactory) {
        this.gamePartFactory = gamePartFactory;
    }

    public void createGame() {
        Game game = new Game(gamePartFactory.getPlayer(), gamePartFactory.getItemService(), gamePartFactory.getGameUI());
        game.start();
    }
}
