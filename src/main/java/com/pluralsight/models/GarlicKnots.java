package com.pluralsight.models;

// ==================== GarlicKnots ====================
// Always $1.50, no options to choose.
public class GarlicKnots implements OrderItem {

    // ==================== Constants ====================
    public static final double PRICE = 1.50;

    // ==================== OrderItem methods ====================
    @Override
    public double getPrice() {
        return PRICE;
    }

    @Override
    public String getDescription() {
        return String.format("Garlic Knots - $%.2f", PRICE);
    }
}
