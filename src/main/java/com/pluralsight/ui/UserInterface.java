package com.pluralsight.ui;

import com.pluralsight.data.ReceiptWriter;
import com.pluralsight.models.*;

import java.util.Scanner;

// ==================== UserInterface ====================
// Runs every screen: Home -> Order -> Add Pizza / Drink / Knots -> Checkout
public class UserInterface {

    // ==================== Menu options ====================
    private static final String[] CRUSTS = {"Thin", "Regular", "Thick", "Cauliflower"};
    private static final int[] SIZES = {8, 12, 16};
    private static final String[] MEATS = {"Pepperoni", "Sausage", "Ham", "Bacon", "Chicken", "Meatball"};
    private static final String[] CHEESES = {"Mozzarella", "Parmesan", "Ricotta", "Goat Cheese", "Feta"};
    private static final String[] REGULAR_TOPPINGS = {"Onions", "Mushrooms", "Bell Peppers", "Olives",
            "Tomatoes", "Spinach", "Basil", "Pineapple", "Anchovies"};
    private static final String[] SAUCES = {"Marinara", "Alfredo", "Pesto", "BBQ", "Buffalo", "Olive Oil"};
    private static final String[] SIDES = {"Red Pepper", "Parmesan"};
    private static final String[] DRINK_SIZES = {"Small", "Medium", "Large"};
    private static final String[] DRINK_FLAVORS = {"Coke", "Sprite", "Lemonade", "Iced Tea", "Water"};

    // ==================== Fields ====================
    private Scanner scanner;
    private Order currentOrder;
    private ReceiptWriter receiptWriter;

    // ==================== Constructor ====================
    public UserInterface() {
        scanner = new Scanner(System.in);
        receiptWriter = new ReceiptWriter();
    }

    // ==================== Home screen ====================
    public void display() {
        boolean running = true;

        while (running) {
            System.out.println("\n===== Welcome to PIZZA-licious =====");
            System.out.println("1) New Order");
            System.out.println("0) Exit");

            int choice = readInt("Choose an option: ");
            switch (choice) {
                case 1:
                    currentOrder = new Order();
                    showOrderScreen();
                    break;
                case 0:
                    running = false;
                    System.out.println("Thanks for visiting PIZZA-licious!");
                    break;
                default:
                    System.out.println("Invalid option, try again.");
            }
        }
    }

    // ==================== Order screen ====================
    private void showOrderScreen() {
        boolean ordering = true;

        while (ordering) {
            System.out.println("\n===== Your Order =====");
            if (currentOrder.getItems().isEmpty()) {
                System.out.println("(no items yet)");
            } else {
                for (OrderItem item : currentOrder.getItems()) {
                    System.out.println("- " + item.getDescription());
                }
                System.out.printf("Current total: $%.2f%n", currentOrder.getTotal());
            }

            System.out.println("\n1) Add Pizza");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Garlic Knots");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");

            int choice = readInt("Choose an option: ");
            switch (choice) {
                case 1:
                    addPizza();
                    break;
                case 2:
                    addDrink();
                    break;
                case 3:
                    addGarlicKnots();
                    break;
                case 4:
                    // checkout returns true when the order is finished (confirmed or cancelled)
                    if (checkout()) {
                        ordering = false;
                    }
                    break;
                case 0:
                    currentOrder = null;
                    System.out.println("Order cancelled.");
                    ordering = false;
                    break;
                default:
                    System.out.println("Invalid option, try again.");
            }
        }
    }

    // ==================== Input helpers ====================
    // Reads a whole number; keeps asking until the user types one
    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }

    // Must pick exactly one option. Returns its index in the array.
    private int chooseOne(String title, String[] options) {
        while (true) {
            System.out.println("\n" + title);
            for (int i = 0; i < options.length; i++) {
                System.out.println((i + 1) + ") " + options[i]);
            }
            int choice = readInt("Choose an option: ");
            if (choice >= 1 && choice <= options.length) {
                return choice - 1;
            }
            System.out.println("Invalid option, try again.");
        }
    }

    // Pick one option or 0 when done. Returns the index, or -1 for done.
    private int chooseMany(String title, String[] options) {
        while (true) {
            System.out.println("\n" + title);
            for (int i = 0; i < options.length; i++) {
                System.out.println((i + 1) + ") " + options[i]);
            }
            System.out.println("0) Done");
            int choice = readInt("Choose an option: ");
            if (choice == 0) {
                return -1;
            }
            if (choice >= 1 && choice <= options.length) {
                return choice - 1;
            }
            System.out.println("Invalid option, try again.");
        }
    }

    private boolean askYesNo(String prompt) {
        System.out.print(prompt);
        String answer = scanner.nextLine().trim();
        return answer.equalsIgnoreCase("y") || answer.equalsIgnoreCase("yes");
    }
}
