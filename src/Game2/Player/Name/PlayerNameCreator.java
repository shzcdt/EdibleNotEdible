package Game2.Player;

import java.util.Scanner;

public class PlayerNameCreator {
    final private boolean notCorrect = false;
    final private boolean correct = true;
    final Scanner scanner;
    private String name;

    public String getName() {
        return name;
    }

    public PlayerNameCreator(Scanner scanner) {
        this.scanner = scanner;
        CheckPlayerName checkPlayerName;
        boolean nameCorrect = notCorrect;
        String name = "";
        while(nameCorrect != correct){
            System.out.println("Write a Player name (max 15 chars): ");
            name = scanner.nextLine().trim();
            checkPlayerName = new CheckPlayerName(name);
            nameCorrect = checkPlayerName.isNameCorrect();
        }
        this.name = name;
    }
}
