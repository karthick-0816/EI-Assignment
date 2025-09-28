package designpatterns.structural.decoratorusecase;

import java.util.Scanner;

public class DecoratorDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String choice = "yes";

        System.out.println("=== Pizza Customization ===");

        do {
            System.out.println("\nChoose base pizza size (Small / Medium / Large): ");
            String size = scanner.nextLine().trim();
            Pizza pizza = new BasePizza(size);

            boolean addingToppings = true;

            while (addingToppings) {
                System.out.println("\nAdd toppings:");
                System.out.println("1 - Extra Cheese ($2.0)");
                System.out.println("2 - Spicy Topping ($1.5)");
                System.out.println("3 - No more toppings");
                System.out.print("Enter choice (1/2/3): ");
                String toppingChoice = scanner.nextLine().trim();

                switch (toppingChoice) {
                    case "1":
                        pizza = new ExtraCheese(pizza);
                        break;
                    case "2":
                        pizza = new SpicyTopping(pizza);
                        break;
                    case "3":
                        addingToppings = false;
                        break;
                    default:
                        System.out.println("Invalid choice! Try again.");
                        break;
                }
            }

            System.out.println("\nYour Pizza: " + pizza.getDescription());
            System.out.println("Total Cost: $" + pizza.getCost());

            System.out.print("\nDo you want to create another pizza? (yes/no): ");
            choice = scanner.nextLine().trim().toLowerCase();

        } while (choice.equals("yes"));

        System.out.println("Exiting Pizza Customization...");
        scanner.close();
    }
}
