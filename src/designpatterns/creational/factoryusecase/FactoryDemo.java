package designpatterns.creational.factoryusecase;

import java.util.Scanner;

public class FactoryDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String choice = "yes";

        System.out.println("=== Digital Art Generator ===");

        do {
            System.out.println("\nSelect Art type to generate: ");
            System.out.println("1 - Pixel Art");
            System.out.println("2 - Sketch Art");
            System.out.print("Enter choice (1/2): ");
            String input = scanner.nextLine().trim();

            ArtGenerator art = null;

            switch (input) {
                case "1":
                    art = ArtFactory.getArt("pixel");
                    break;
                case "2":
                    art = ArtFactory.getArt("sketch");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
                    continue;
            }

            System.out.print("How many art pieces do you want to generate? ");
            int count = 1;
            try {
                count = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number, defaulting to 1.");
            }

            for (int i = 0; i < count; i++) {
                art.generateArt();
            }

            System.out.print("\nDo you want to generate another art piece? (yes/no): ");
            choice = scanner.nextLine().trim().toLowerCase();

        } while (choice.equals("yes"));

        System.out.println("Exiting Digital Art Generator...");
        scanner.close();
    }
}
