package converter;

import java.util.Scanner;

public class TemperatureConverter {

    public static void startConverter() {

        Scanner scanner = new Scanner(System.in);
        int choice;

        do {

            System.out.println("\n=====================================");
            System.out.println("      TEMPERATURE CONVERTER");
            System.out.println("=====================================");
            System.out.println("1. Celsius to Fahrenheit");
            System.out.println("2. Fahrenheit to Celsius");
            System.out.println("3. Celsius to Kelvin");
            System.out.println("4. Kelvin to Celsius");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Temperature in Celsius: ");
                    double c = scanner.nextDouble();
                    double f = (c * 9 / 5) + 32;
                    System.out.printf("Temperature in Fahrenheit: %.2f°F%n", f);
                    break;

                case 2:
                    System.out.print("Enter Temperature in Fahrenheit: ");
                    f = scanner.nextDouble();
                    c = (f - 32) * 5 / 9;
                    System.out.printf("Temperature in Celsius: %.2f°C%n", c);
                    break;

                case 3:
                    System.out.print("Enter Temperature in Celsius: ");
                    c = scanner.nextDouble();
                    double k = c + 273.15;
                    System.out.printf("Temperature in Kelvin: %.2f K%n", k);
                    break;

                case 4:
                    System.out.print("Enter Temperature in Kelvin: ");
                    k = scanner.nextDouble();
                    c = k - 273.15;
                    System.out.printf("Temperature in Celsius: %.2f°C%n", c);
                    break;

                case 5:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid Choice! Please try again.");
            }

        } while (choice != 5);

    }
}