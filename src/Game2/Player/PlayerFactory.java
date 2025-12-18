package Game2;

import java.util.Scanner;

public class PlayerFactory {
    private final Scanner scanner;

    public PlayerFactory(Scanner scanner) {
        this.scanner = scanner;
    }

    public Player createPlayer() {
        String name = checkName();
        int health = checkHealth();
        return new Player(name, health);
    }

    public String checkName() {
        while (true) {
            System.out.println("Write a Player name (max 15 chars): ");
            String name = scanner.nextLine().trim();

            if (name.isEmpty()) {
                System.out.println("Name cannot be Empty");
            } else if (name.length() > 15) {
                System.out.println("Name too long (max 15 letters)");
            } else {
                return name;
            }
        }

    }

    public int checkHealth() {
        while (true) {
            System.out.println("Write a Player health (1-100): ");
            if (!scanner.hasNextInt()) {
                System.out.println("Please enter the number");
                scanner.next();
                continue;
            }

            int health = scanner.nextInt();
            scanner.nextLine();

            if (health <= 0) {
                System.out.println("Health cannot be 0 and less of 0");
            } else if (health > 100) {
                System.out.println("Health too big (max 100)");
            } else {
                return health;
            }
        }
    }
}
