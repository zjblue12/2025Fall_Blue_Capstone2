package org.example;

import org.example.Enums.*;
import java.util.Scanner;

public class UserInterface {

    private final Scanner scanner = new Scanner(System.in);

    public void start() {
        Order currentOrder = new Order();
        boolean running = true;

        while (running) {
            System.out.println("\n===== DELI-CIOUS SANDWICHES =====");
            System.out.println("1) Add Sandwich");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Side");
            System.out.println("4) View Current Order");
            System.out.println("5) Checkout");
            System.out.println("6) Exit");
            System.out.print("Choose an option: ");

            int choice = readInt();

            switch (choice) {
                case 1 -> addSandwich(currentOrder);
                case 2 -> addDrink(currentOrder);
                case 3 -> addSide(currentOrder);
                case 4 -> System.out.println(currentOrder); // Order.toString prints receipt
                case 5 -> {
                    if (checkout(currentOrder)) {
                        currentOrder = new Order(); // start a fresh order only on successful checkout
                    }
                }
                case 6 -> {
                    running = false;
                    System.out.println("Goodbye!");
                }
                default -> System.out.println("Invalid option — try again.");
            }
        }
    }

    // -----------------------------
    private void addSandwich(Order order) {
        System.out.println("\n--- BUILD A SANDWICH ---");

        // Choose size
        System.out.println("Choose size:");
        for (int i = 0; i < SandwichSize.values().length; i++) {
            SandwichSize s = SandwichSize.values()[i];
            System.out.println((i + 1) + ") " + s + " ($" + s.getBasePrice() + ")");
        }
        SandwichSize size = SandwichSize.values()[readInt() - 1];

        // Choose bread
        System.out.println("Choose bread:");
        for (int i = 0; i < BreadType.values().length; i++) {
            BreadType b = BreadType.values()[i];
            System.out.println((i + 1) + ") " + b.getDisplayName());
        }
        BreadType bread = BreadType.values()[readInt() - 1];

        boolean toasted = askYes("Toasted? (y/n): ");
        Sandwich sandwich = new Sandwich(bread, size, toasted);

        // Meats
        if (askYes("Add meats? (y/n): ")) {
            addMeatsToSandwich(sandwich);
            if (askYes("Add extra meat portion? (y/n): ")) {
                int extra = askInt("How many extra portions?: ");
                addExtraMeat(sandwich, extra);
            }
        }

        // Cheese
        if (askYes("Add cheese? (y/n): ")) {
            addCheesesToSandwich(sandwich);
            if (askYes("Add extra cheese portion? (y/n): ")) {
                int extra = askInt("How many extra cheese portions?: ");
                addExtraCheese(sandwich, extra);
            }
        }

        // Toppings
        if (askYes("Add toppings? (y/n): ")) addToppingsToSandwich(sandwich);

        // Sauces
        if (askYes("Add sauces? (y/n): ")) addSaucesToSandwich(sandwich);

        order.addItem(sandwich);
        System.out.println("Sandwich added!");
    }

    private void addMeatsToSandwich(Sandwich sandwich) {
        System.out.println("Choose meats (enter numbers, 0 to finish):");
        for (int i = 0; i < MeatType.values().length; i++) {
            MeatType m = MeatType.values()[i];
            System.out.println((i + 1) + ") " + m.getDisplayName()
                    + " ($" + String.format("%.2f", m.getPriceForSize(sandwich.getSize())) + " for this size)");
        }
        while (true) {
            int choice = readInt();
            if (choice == 0) break;
            if (choice < 1 || choice > MeatType.values().length) {
                System.out.println("Invalid choice.");
                continue;
            }
            MeatType selected = MeatType.values()[choice - 1];
            sandwich.addIngredient(new Ingredient(IngredientType.MEAT, selected, 1));
            System.out.println(selected.getDisplayName() + " added.");
        }
    }

    private void addCheesesToSandwich(Sandwich sandwich) {
        System.out.println("Choose cheeses (enter numbers, 0 to finish):");
        for (int i = 0; i < CheeseType.values().length; i++) {
            CheeseType c = CheeseType.values()[i];
            System.out.println((i + 1) + ") " + c.getDisplayName()
                    + " ($" + String.format("%.2f", c.getPriceForSize(sandwich.getSize())) + " for this size)");
        }
        while (true) {
            int choice = readInt();
            if (choice == 0) break;
            if (choice < 1 || choice > CheeseType.values().length) {
                System.out.println("Invalid choice.");
                continue;
            }
            CheeseType selected = CheeseType.values()[choice - 1];
            sandwich.addIngredient(new Ingredient(IngredientType.CHEESE, selected, 1));
            System.out.println(selected.getDisplayName() + " added.");
        }
    }

    private void addToppingsToSandwich(Sandwich sandwich) {
        System.out.println("Choose toppings (enter numbers, 0 to finish):");
        for (int i = 0; i < ToppingType.values().length; i++) {
            ToppingType t = ToppingType.values()[i];
            System.out.println((i + 1) + ") " + t.getDisplayName());
        }
        while (true) {
            int choice = readInt();
            if (choice == 0) break;
            if (choice < 1 || choice > ToppingType.values().length) {
                System.out.println("Invalid choice.");
                continue;
            }
            ToppingType selected = ToppingType.values()[choice - 1];
            sandwich.addIngredient(new Ingredient(IngredientType.TOPPING, selected, 1));
            System.out.println(selected.getDisplayName() + " added.");
        }
    }

    private void addSaucesToSandwich(Sandwich sandwich) {
        System.out.println("Choose sauces (enter numbers, 0 to finish):");
        for (int i = 0; i < SauceType.values().length; i++) {
            SauceType s = SauceType.values()[i];
            System.out.println((i + 1) + ") " + s.getDisplayName());
        }
        while (true) {
            int choice = readInt();
            if (choice == 0) break;
            if (choice < 1 || choice > SauceType.values().length) {
                System.out.println("Invalid choice.");
                continue;
            }
            SauceType selected = SauceType.values()[choice - 1];
            sandwich.addIngredient(new Ingredient(IngredientType.SAUCE, selected, 1));
            System.out.println(selected.getDisplayName() + " added.");
        }
    }

    private void addExtraMeat(Sandwich sandwich, int extra) {
        System.out.println("Which meat to apply extras to?");
        for (int i = 0; i < MeatType.values().length; i++) {
            System.out.println((i + 1) + ") " + MeatType.values()[i].getDisplayName());
        }
        int choice = readInt();
        if (choice < 1 || choice > MeatType.values().length) {
            System.out.println("Invalid selection. Skipping extra meat.");
            return;
        }
        MeatType chosen = MeatType.values()[choice - 1];
        sandwich.addIngredient(new Ingredient(IngredientType.MEAT, chosen, extra));
    }

    private void addExtraCheese(Sandwich sandwich, int extra) {
        System.out.println("Which cheese to apply extras to?");
        for (int i = 0; i < CheeseType.values().length; i++) {
            System.out.println((i + 1) + ") " + CheeseType.values()[i].getDisplayName());
        }
        int choice = readInt();
        if (choice < 1 || choice > CheeseType.values().length) {
            System.out.println("Invalid selection. Skipping extra cheese.");
            return;
        }
        CheeseType chosen = CheeseType.values()[choice - 1];
        sandwich.addIngredient(new Ingredient(IngredientType.CHEESE, chosen, extra));
    }

    // -----------------------------
    private void addDrink(Order order) {
        System.out.println("\n--- ADD A DRINK ---");

        for (int i = 0; i < DrinkType.values().length; i++) {
            DrinkType d = DrinkType.values()[i];
            if (d.hasFixedPrice())
                System.out.println((i + 1) + ") " + d.getDisplayName() + " - $" + d.getFixedPrice() + " (fixed)");
            else
                System.out.println((i + 1) + ") " + d.getDisplayName());
        }

        DrinkType type = DrinkType.values()[readInt() - 1];

        DrinkSize size = null;
        if (!type.hasFixedPrice()) {
            System.out.println("Choose drink size:");
            for (int i = 0; i < DrinkSize.values().length; i++) {
                DrinkSize s = DrinkSize.values()[i];
                System.out.println((i + 1) + ") " + s + " - $" + s.getPrice());
            }
            size = DrinkSize.values()[readInt() - 1];
        }

        order.addItem(new Drink(type, size));
        System.out.println("Drink added!");
    }

    private void addSide(Order order) {
        System.out.println("\n--- ADD A SIDE ---");
        for (int i = 0; i < SideType.values().length; i++) {
            SideType s = SideType.values()[i];
            System.out.println((i + 1) + ") " + s.getDisplayName() + " - $" + s.getPrice());
        }
        SideType type = SideType.values()[readInt() - 1];
        order.addItem(new Side(type));
        System.out.println("Side added!");
    }

    /**
     * Checkout now returns true only when the order was successfully completed and saved.
     * Enforces rule: if there are 0 sandwiches, require at least one drink or side.
     */
    private boolean checkout(Order order) {
        System.out.println("\n===== CHECKOUT =====");
        System.out.println(order);
        System.out.println("Total: $" + String.format("%.2f", order.getTotalPrice()));

        // Enforce "if 0 sandwiches then must have chips or a drink"
        boolean hasSandwich = order.getItems().stream().anyMatch(i -> i instanceof Sandwich);
        boolean hasDrinkOrSide = order.getItems().stream().anyMatch(i -> (i instanceof Drink) || (i instanceof Side));

        if (!hasSandwich && !hasDrinkOrSide) {
            System.out.println("Your order has 0 sandwiches — you must add at least one drink or side.");
            return false;
        }

        if (askYes("Save receipt? (y/n): ")) {
            String text = String.join("\n", order.toReceiptLines());
            ReceiptFileManager.saveReceipt(text);
            System.out.println("Receipt saved.");
        } else {
            System.out.println("Receipt not saved.");
        }
        System.out.println("Order completed.");
        return true;
    }

    // -----------------------------
    private int readInt() {
        while (true) {
            try {
                String line = scanner.nextLine().trim();
                return Integer.parseInt(line);
            } catch (Exception e) {
                System.out.print("Enter a valid number: ");
            }
        }
    }

    private boolean askYes(String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim().toLowerCase();
        return input.equals("y") || input.equals("yes");
    }

    private boolean readYes() {
        String input = scanner.nextLine().trim().toLowerCase();
        return input.equals("y") || input.equals("yes");
    }

    private int askInt(String prompt) {
        System.out.print(prompt);
        return readInt();
    }
}
