package designpatterns.behavioral.observerusecase;

import java.util.Scanner;

public class ObserverDemo {
    public static void main(String[] args) {
        Greenhouse greenhouse = new Greenhouse();

        // Add devices (observers)
        Sprinkler sprinkler = new Sprinkler();
        Heater heater = new Heater();
        UVLamp uvLamp = new UVLamp();

        greenhouse.addDevice(sprinkler);
        greenhouse.addDevice(heater);
        greenhouse.addDevice(uvLamp);

        Scanner scanner = new Scanner(System.in);
        String choice = "yes"; // initialize to enter the loop

        System.out.println("=== Smart Greenhouse Monitoring ===");

        do {
            System.out.println("\nEnter sensor type (moisture / temperature / light): ");
            String condition = scanner.nextLine().trim().toLowerCase();

            System.out.println("Enter sensor value: ");
            double value = 0;

            // Validate numeric input
            try {
                value = Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Try again.");
                continue;
            }

            greenhouse.setCondition(condition, value);

            System.out.println("\nDo you want to enter another reading? (yes/no): ");
            choice = scanner.nextLine().trim().toLowerCase();

        } while (choice.equals("yes"));

        System.out.println("Exiting Smart Greenhouse Monitoring...");
        scanner.close();
    }
}
