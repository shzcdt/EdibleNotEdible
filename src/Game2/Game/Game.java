package Game2.Game;

import Game2.Interfaces.GameUI;
import Game2.Item.Item;
import Game2.Item.ItemService;
import Game2.Player.Player;

public class Game {
    private final Player player;
    private final ItemService itemService;
    private final GameUI gameUI;
    private int score;
    private int round;

    public Game(Player player, ItemService itemService, GameUI gameUI) {
        this.player = player;
        this.itemService = itemService;
        this.gameUI = gameUI;
        this.score = 0;
        this.round = 1;
    }

    public void start() {
        gameUI.showWelcome(player);

        while (player.isAlive() && !isGameFinished()) {
            playRound();
        }

        gameUI.showGameOver(score, round, player);
    }

    public void playRound() {
        Item item = itemService.getRandomWord();
        gameUI.showRoundInfo(round, score, player.getHealth());
        boolean playerAnswer = gameUI.askQuestions(item);
        boolean isCorrect = (item.isEdible() == playerAnswer);
        processRoundResults(isCorrect, item);
        round++;
    }

    private void processRoundResults(boolean isCorrect, Item item) {
        if (isCorrect) {
            score += item.nutritionalValue();
            gameUI.showWrongAnswer(item, player);
        } else {
            if (!item.isEdible()) {
                player.takeDamage(item.nutritionalValue());
            }
            gameUI.showWrongAnswer(item, player);
        }
    }

    private boolean isGameFinished() {
        return round > itemService.getWordPool().size();
    }
}
