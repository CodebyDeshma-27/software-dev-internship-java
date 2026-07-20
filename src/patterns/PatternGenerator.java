package patterns;

import java.util.Scanner;

public class PatternGenerator {

    public static void showPatterns() {

        Scanner scanner = new Scanner(System.in);
        int choice;

        do {

            System.out.println("\n========================================");
            System.out.println("        PATTERN GENERATOR");
            System.out.println("========================================");
            System.out.println("1. Star Pyramid");
            System.out.println("2. Number Pyramid");
            System.out.println("3. Floyd's Triangle");
            System.out.println("4. Reverse Star Triangle");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    starPyramid(scanner);
                    break;

                case 2:
                    numberPyramid(scanner);
                    break;

                case 3:
                    floydTriangle(scanner);
                    break;

                case 4:
                    reverseTriangle(scanner);
                    break;

                case 5:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

    }

    private static void starPyramid(Scanner scanner) {

        System.out.print("Enter number of rows: ");
        int rows = scanner.nextInt();

        for (int i = 1; i <= rows; i++) {

            for (int j = 1; j <= rows - i; j++)
                System.out.print(" ");

            for (int k = 1; k <= (2 * i - 1); k++)
                System.out.print("*");

            System.out.println();
        }

    }

    private static void numberPyramid(Scanner scanner) {

        System.out.print("Enter number of rows: ");
        int rows = scanner.nextInt();

        for (int i = 1; i <= rows; i++) {

            for (int j = 1; j <= rows - i; j++)
                System.out.print(" ");

            for (int k = 1; k <= i; k++)
                System.out.print(k + " ");

            System.out.println();
        }

    }

    private static void floydTriangle(Scanner scanner) {

        System.out.print("Enter number of rows: ");
        int rows = scanner.nextInt();

        int num = 1;

        for (int i = 1; i <= rows; i++) {

            for (int j = 1; j <= i; j++) {
                System.out.print(num + " ");
                num++;
            }

            System.out.println();
        }

    }

    private static void reverseTriangle(Scanner scanner) {

        System.out.print("Enter number of rows: ");
        int rows = scanner.nextInt();

        for (int i = rows; i >= 1; i--) {

            for (int j = 1; j <= i; j++)
                System.out.print("* ");

            System.out.println();
        }

    }

}