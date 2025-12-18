package Game2;

import Game2.Game.GameInitializer;
import Game2.Game.GamePartFactory;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GamePartFactory gamePartFactory = new GamePartFactory(scanner);
        GameInitializer gameInitializer = new GameInitializer(gamePartFactory);
        gameInitializer.createGame();
    }
}
