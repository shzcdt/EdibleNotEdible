package Game2.Interfaces;

import Game2.Player.Player;
import Game2.Item.Item;

public interface GameUI {
    void showWelcome(Player player);
    void showRoundInfo(int round, int score, int playerHealth);
    boolean askQuestions(Item item);
    void showWrongAnswer(Item item, Player player);
    void showGameOver(int score, int rounds, Player player);
}
