package designpatterns.behavioral.strategyusecase;

import java.util.Scanner;

public class StrategyDemo {
    public static void main(String[] args) {
        NPC npc = new NPC();
        Scanner scanner = new Scanner(System.in);
        String choice = "yes";

        System.out.println("=== Game NPC Strategy Simulation ===");

        do {
            System.out.println("\nSelect NPC mood/strategy: ");
            System.out.println("1 - Aggressive");
            System.out.println("2 - Defensive");
            System.out.print("Enter choice (1/2): ");
            String input = scanner.nextLine().trim();

            switch (input) {
                case "1":
                    npc.setStrategy(new AggressiveStrategy());
                    break;
                case "2":
                    npc.setStrategy(new DefensiveStrategy());
                    break;
                default:
                    System.out.println("Invalid choice! NPC will stay idle.");
                    npc.setStrategy(null);
                    break;
            }

            System.out.print("Enter number of attacks to perform: ");
            int attacks = 1;
            try {
                attacks = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number, defaulting to 1 attack.");
            }

            for (int i = 0; i < attacks; i++) {
                npc.performAttack();
            }

            System.out.print("\nDo you want to change NPC strategy again? (yes/no): ");
            choice = scanner.nextLine().trim().toLowerCase();

        } while (choice.equals("yes"));

        System.out.println("Exiting NPC Strategy Simulation...");
        scanner.close();
    }
}
