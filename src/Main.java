import java.util.Scanner;

import game.GuessGame;
import patterns.PatternGenerator;
import taskmanager.TaskManager;
import converter.TemperatureConverter;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("\n======================================");
            System.out.println(" INTEGRATED JAVA UTILITY SYSTEM");
            System.out.println("======================================");
            System.out.println("1. Number Guessing Game");
            System.out.println("2. Pattern Generator");
            System.out.println("3. Task Manager");
            System.out.println("4. Temperature Converter");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();

           switch(choice){

    case 1:
        GuessGame.startGame();
        break;

    case 2:
        PatternGenerator.showPatterns();
        break;

    case 3:
        TaskManager.start();
        break;

    case 4:
        TemperatureConverter.startConverter();
        break;

    case 5:
        System.out.println("Thank you for using the application.");
        System.exit(0);

    default:
        System.out.println("Invalid Choice.");
}
        }

    }

}