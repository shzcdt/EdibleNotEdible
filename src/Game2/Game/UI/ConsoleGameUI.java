package Game2.Game.UI;

import Game2.Interfaces.GameUI;
import Game2.Item.Item;
import Game2.Player.Player;

import java.util.Scanner;

public class ConsoleGameUI implements GameUI {
    private final Scanner scanner;

    public ConsoleGameUI(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public void showWelcome(Player player) {
        System.out.println("=== Игра 'Съедобное-Несъедобное' ===");
        System.out.println("Игрок: " + player.getName());
        System.out.println("Здоровье: " + player.getHealth());
        System.out.println("Нажмите Enter чтобы начать...");
        scanner.nextLine();
    }

    @Override
    public void showRoundInfo(int round, int score, int playerHealth) {
        System.out.println("=== Раунд" + round + " ===");
        System.out.println("Собрано очков: " + score);
        System.out.println("Здоровье игрока: " + playerHealth);
        System.out.println("===========================");
    }

    @Override
    public boolean askQuestions(Item item){
        System.out.println("\nСлово: " + item.name());
        System.out.print("Это съедобное? (y/n)");

        while(true) {
            String input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("y") || input.equals("да")){
                return true;
            } else if(input.equals("n") || input.equals("нет")){
                return false;
            } else{
                System.out.println("Пожалуйста, введите 'y', 'n' ");
            }
        }
    }

    @Override
    public void showWrongAnswer(Item item, Player player){
        System.out.println("===========================");
        System.out.println("Правильный ответ: " + item.name() + ": " + (item.isEdible() ? "Съедобное" : "Несъедобное"));
        System.out.println("Здоровье " + player.getName() + ": " + player.getHealth());
        System.out.println("===========================");
    }

    @Override
    public void showGameOver(int score, int rounds, Player player){
        System.out.println("===========================");
        System.out.println("Мои поздравления: " + (player.isAlive() ? "Вы прошли игру и набрали: " + score + " очков!" + "Также прошел: " + rounds + " раундов!" : "Ты проебал хахахаха фига ты лалка и набрал: " + score + " очков." + "Пройдя всего: " + (rounds - 1) + " раундов."));
        System.out.println("===========================");
        scanner.nextLine();
    }

}
