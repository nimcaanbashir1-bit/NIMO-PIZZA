package com.pluralsight.ui;

import com.pluralsight.data.OrderCsvWriter;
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
    private OrderCsvWriter csvWriter;

    // ==================== Constructor ====================
    public UserInterface() {
        scanner = new Scanner(System.in);
        receiptWriter = new ReceiptWriter();
        csvWriter = new OrderCsvWriter();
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

    // ==================== Add Pizza ====================
    private void addPizza() {
        System.out.println("\n===== Add Pizza =====");
        System.out.println("1) Build your own");
        System.out.println("2) Margherita (signature)");
        System.out.println("3) Veggie (signature)");
        int type = readInt("Choose an option: ");

        Pizza pizza;
        if (type == 2) {
            pizza = new Margherita();
            removeToppings(pizza);
        } else if (type == 3) {
            pizza = new Veggie();
            removeToppings(pizza);
        } else {
            int crustIndex = chooseOne("Select your crust:", CRUSTS);
            int sizeIndex = chooseOne("Pizza size:", new String[]{"8\" Personal", "12\" Medium", "16\" Large"});
            pizza = new Pizza(SIZES[sizeIndex], CRUSTS[crustIndex], false);
        }

        // Toppings (works for both build-your-own and signature pizzas)
        addPremiumToppings(pizza, "Meat", MEATS);
        addPremiumToppings(pizza, "Cheese", CHEESES);
        addRegularToppings(pizza, "Other toppings", REGULAR_TOPPINGS, "Topping");
        addRegularToppings(pizza, "Sauces", SAUCES, "Sauce");
        addRegularToppings(pizza, "Sides", SIDES, "Side");

        boolean stuffed = askYesNo(String.format(
                "Would you like stuffed crust? (+$%.2f) (y/n): ", Pizza.STUFFED_CRUST_PRICE));
        pizza.setStuffedCrust(stuffed);

        currentOrder.addItem(pizza);
        System.out.println("Added: " + pizza.getDescription());
    }

    // Lets the customer remove toppings from a signature pizza
    private void removeToppings(Pizza pizza) {
        System.out.println("\nThis pizza comes with: " + pizza.getToppings());
        while (true) {
            System.out.print("Type a topping to remove (or press Enter to keep the rest): ");
            String name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                return;
            }
            if (pizza.removeTopping(name)) {
                System.out.println("Removed " + name + ". Now: " + pizza.getToppings());
            } else {
                System.out.println("That topping is not on this pizza.");
            }
        }
    }

    // Meats and cheeses: pick as many as you want, each can be extra
    private void addPremiumToppings(Pizza pizza, String type, String[] options) {
        while (true) {
            int index = chooseMany(type + " (cost extra):", options);
            if (index == -1) {
                return;
            }
            boolean extra = askYesNo("Extra " + options[index] + "? (y/n): ");
            if (type.equals("Meat")) {
                pizza.addTopping(new Meat(options[index], extra));
            } else {
                pizza.addTopping(new Cheese(options[index], extra));
            }
            System.out.println("Added " + options[index]);
        }
    }

    // Regular toppings, sauces, sides: free, pick as many as you want
    private void addRegularToppings(Pizza pizza, String title, String[] options, String category) {
        while (true) {
            int index = chooseMany(title + " (included):", options);
            if (index == -1) {
                return;
            }
            boolean extra = askYesNo("Extra " + options[index] + "? (y/n): ");
            pizza.addTopping(new RegularTopping(options[index], extra, category));
            System.out.println("Added " + options[index]);
        }
    }

    // ==================== Add Drink ====================
    private void addDrink() {
        System.out.println("\n===== Add Drink =====");
        int sizeIndex = chooseOne("Drink size (Small $2.00, Medium $2.50, Large $3.00):", DRINK_SIZES);
        int flavorIndex = chooseOne("Flavor:", DRINK_FLAVORS);

        Drink drink = new Drink(DRINK_SIZES[sizeIndex], DRINK_FLAVORS[flavorIndex]);
        currentOrder.addItem(drink);
        System.out.println("Added: " + drink.getDescription());
    }

    // ==================== Add Garlic Knots ====================
    private void addGarlicKnots() {
        GarlicKnots knots = new GarlicKnots();
        currentOrder.addItem(knots);
        System.out.println("Added: " + knots.getDescription());
    }

    // ==================== Checkout ====================
    // Returns true if the order is done (confirmed or cancelled),
    // false if the customer should go back to the order screen.
    private boolean checkout() {
        if (!currentOrder.isValid()) {
            System.out.println("Your order is empty. Add a pizza, drink or garlic knots first.");
            return false;
        }

        System.out.println();
        System.out.println(currentOrder.getDetails());
        System.out.println("1) Confirm");
        System.out.println("0) Cancel");

        int choice = readInt("Choose an option: ");
        if (choice == 1) {
            receiptWriter.saveReceipt(currentOrder);
            csvWriter.appendOrder(currentOrder);
            System.out.println("Thank you for your order!");
        } else {
            System.out.println("Order cancelled.");
        }
        currentOrder = null;
        return true;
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
