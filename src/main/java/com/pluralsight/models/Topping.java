package com.pluralsight.models;

// ==================== Topping ====================
// Parent class for every topping. It holds what all toppings share
// (a name, and whether the customer asked for extra).
// It is abstract because each kind of topping is priced differently,
// so every subclass must write its own getPrice().
public abstract class Topping {

    // ==================== Fields ====================
    private String name;
    private boolean extra;

    // ==================== Constructor ====================
    public Topping(String name, boolean extra) {
        this.name = name;
        this.extra = extra;
    }

    // ==================== Getters ====================
    public String getName() {
        return name;
    }

    public boolean isExtra() {
        return extra;
    }

    // ==================== Pricing ====================
    // size is 8, 12 or 16 (inches)
    public abstract double getPrice(int size);

    // ==================== Display ====================
    @Override
    public String toString() {
        if (extra) {
            return name + " (extra)";
        }
        return name;
    }
}
