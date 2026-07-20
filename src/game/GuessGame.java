package game;

import java.util.Random;
import java.util.Scanner;

public class GuessGame {

    public static void startGame() {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int secretNumber = random.nextInt(100) + 1;
        int guess = 0;
        int attempts = 0;

        System.out.println("\n========================================");
        System.out.println("        NUMBER GUESSING GAME");
        System.out.println("========================================");
        System.out.println("I have selected a number between 1 and 100.");
        System.out.println("Try to guess it!");

        while (guess != secretNumber) {

            System.out.print("\nEnter your guess: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                scanner.next();
                continue;
            }

            guess = scanner.nextInt();
            attempts++;

            if (guess < secretNumber) {
                System.out.println("Too Low!");
            }
            else if (guess > secretNumber) {
                System.out.println("Too High!");
            }
            else {
                System.out.println("\nCongratulations!");
                System.out.println("You guessed the correct number.");
                System.out.println("Total Attempts : " + attempts);
            }

        }

        System.out.println("----------------------------------------");
    }
}