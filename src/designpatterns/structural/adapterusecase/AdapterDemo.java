package designpatterns.structural.adapterusecase;

import java.util.Scanner;

public class AdapterDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String choice = "yes";

        System.out.println("=== Smart Home Device Controller ===");

        // Initialize devices
        SmartDevice smartBulb = new SmartBulb();
        SmartDevice irTV = new IRTVAdapter(new IRTV());

        do {
            System.out.println("\nSelect device to control:");
            System.out.println("1 - Smart Bulb");
            System.out.println("2 - IR TV");
            System.out.print("Enter choice (1/2): ");
            String deviceChoice = scanner.nextLine().trim();

            SmartDevice device = null;
            switch (deviceChoice) {
                case "1":
                    device = smartBulb;
                    break;
                case "2":
                    device = irTV;
                    break;
                default:
                    System.out.println("Invalid device choice!");
                    continue;
            }

            System.out.println("Select action:");
            System.out.println("1 - Turn ON");
            System.out.println("2 - Turn OFF");
            System.out.print("Enter choice (1/2): ");
            String actionChoice = scanner.nextLine().trim();

            switch (actionChoice) {
                case "1":
                    device.turnOn();
                    break;
                case "2":
                    device.turnOff();
                    break;
                default:
                    System.out.println("Invalid action choice!");
                    break;
            }

            System.out.print("\nDo you want to control another device? (yes/no): ");
            choice = scanner.nextLine().trim().toLowerCase();

        } while (choice.equals("yes"));

        System.out.println("Exiting Smart Home Device Controller...");
        scanner.close();
    }
}
