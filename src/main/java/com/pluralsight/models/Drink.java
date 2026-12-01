package com.pluralsight.models;

// ==================== Drink ====================
// Small 2.00, Medium 2.50, Large 3.00
public class Drink implements OrderItem {

    // ==================== Fields ====================
    private String size;    // Small, Medium, Large
    private String flavor;

    // ==================== Constructor ====================
    public Drink(String size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }

    // ==================== Getters ====================
    public String getSize() {
        return size;
    }

    public String getFlavor() {
        return flavor;
    }

    // ==================== OrderItem methods ====================
    @Override
    public double getPrice() {
        switch (size) {
            case "Small":
                return 2.00;
            case "Medium":
                return 2.50;
            case "Large":
                return 3.00;
            default:
                return 0;
        }
    }

    @Override
    public String getDescription() {
        return String.format("%s %s drink - $%.2f", size, flavor, getPrice());
    }
}
