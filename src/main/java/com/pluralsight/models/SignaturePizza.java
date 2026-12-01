package com.pluralsight.models;

// ==================== SignaturePizza (bonus) ====================
// A pizza that starts with preset toppings. It IS a Pizza, so the
// customer can still add or remove toppings like any other pizza.
public abstract class SignaturePizza extends Pizza {

    // ==================== Fields ====================
    private String name;

    // ==================== Constructor ====================
    public SignaturePizza(String name, int size, String crust) {
        super(size, crust, false);
        this.name = name;
    }

    // ==================== Getters ====================
    public String getName() {
        return name;
    }

    // ==================== Display ====================
    // Overrides Pizza's title so the receipt shows the pizza's name
    @Override
    public String getTitle() {
        return name + " - " + super.getTitle();
    }
}
