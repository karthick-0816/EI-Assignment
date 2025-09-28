package designpatterns.creational.builderusecase;

import java.util.Scanner;

public class BuilderDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String choice = "yes";

        System.out.println("=== Robot Assembly Builder ===");

        do {
            RobotBuilder builder = new RobotBuilder();

            System.out.println("\nChoose Head type (Basic / Advanced / AI): ");
            String head = scanner.nextLine().trim();
            builder.buildHead(head);

            System.out.println("Choose Body type (Light / Heavy / Armored): ");
            String body = scanner.nextLine().trim();
            builder.buildBody(body);

            System.out.println("Choose Arms type (Hydraulic / Mechanical / Laser): ");
            String arms = scanner.nextLine().trim();
            builder.buildArms(arms);

            System.out.println("Choose Legs type (Wheeled / Bipedal / Quadruped): ");
            String legs = scanner.nextLine().trim();
            builder.buildLegs(legs);

            Robot robot = builder.build();
            robot.showSpecs();

            System.out.print("\nDo you want to build another robot? (yes/no): ");
            choice = scanner.nextLine().trim().toLowerCase();

        } while (choice.equals("yes"));

        System.out.println("Exiting Robot Assembly Builder...");
        scanner.close();
    }
}
