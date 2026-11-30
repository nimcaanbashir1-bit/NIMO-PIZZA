package com.pluralsight.models;

// ==================== RegularTopping ====================
// Covers regular toppings, sauces and sides. These are all free,
// so one class handles them. "category" remembers which group
// it came from ("Topping", "Sauce" or "Side") for the receipt.
public class RegularTopping extends Topping {

    // ==================== Fields ====================
    private String category;

    // ==================== Constructor ====================
    public RegularTopping(String name, boolean extra, String category) {
        super(name, extra);
        this.category = category;
    }

    // ==================== Getters ====================
    public String getCategory() {
        return category;
    }

    // ==================== Pricing ====================
    @Override
    public double getPrice(int size) {
        return 0; // included in the price of the pizza
    }
}