package Game2.Game;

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
