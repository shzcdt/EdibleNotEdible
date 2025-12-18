package Game2.Player.UI;

import Game2.Interfaces.PlayerExceptionsUI;

public class ConsolePlayerExceptionsUI implements PlayerExceptionsUI {

    @Override
    public void showHealthExNotNumber(){
        System.out.println("Please enter the number");
    }

    @Override
    public void showHealthExCorrectNumber(){
        System.out.println("Health should be between 1 and 100");
    }

    @Override
    public void showNameExEmpty(){
        System.out.println("Name cannot be Empty");
    }

    @Override
    public void showNameExTooLong(){
        System.out.println("Name too long (max 15 letters)");
    }

    @Override
    public void showNameExNotString(){
        System.out.println("Write wrong Name");
    }
}
