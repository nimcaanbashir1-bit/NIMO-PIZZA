package com.pluralsight.models;

import java.util.ArrayList;

// ==================== Pizza ====================
// The core item. A pizza HAS a list of toppings.
// Its price = crust price for its size + every topping's price
// (+ stuffed crust if chosen).
public class Pizza implements OrderItem {

    // ==================== Constants ====================
    // The PDF does not give a stuffed crust price.
    // Change this to whatever you decide (and note it in the README).
    public static final double STUFFED_CRUST_PRICE = 2.00;

    // ==================== Fields ====================
    private int size;              // 8, 12 or 16
    private String crust;          // thin, regular, thick, cauliflower
    private boolean stuffedCrust;
    private ArrayList<Topping> toppings;

    // ==================== Constructor ====================
    public Pizza(int size, String crust, boolean stuffedCrust) {
        this.size = size;
        this.crust = crust;
        this.stuffedCrust = stuffedCrust;
        this.toppings = new ArrayList<>();
    }

    // ==================== Getters / Setters ====================
    public int getSize() {
        return size;
    }

    public String getCrust() {
        return crust;
    }

    public boolean isStuffedCrust() {
        return stuffedCrust;
    }

    public void setStuffedCrust(boolean stuffedCrust) {
        this.stuffedCrust = stuffedCrust;
    }

    public ArrayList<Topping> getToppings() {
        return toppings;
    }

    // ==================== Toppings ====================
    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    // Removes the first topping with this name. Returns true if one was found.
    public boolean removeTopping(String name) {
        for (int i = 0; i < toppings.size(); i++) {
            if (toppings.get(i).getName().equalsIgnoreCase(name)) {
                toppings.remove(i);
                return true;
            }
        }
        return false;
    }

    // ==================== Pricing ====================
    public double getCrustPrice() {
        switch (size) {
            case 8:
                return 8.50;
            case 12:
                return 12.00;
            case 16:
                return 16.50;
            default:
                return 0;
        }
    }

    @Override
    public double getPrice() {
        double total = getCrustPrice();

        for (Topping topping : toppings) {
            total += topping.getPrice(size);
        }

        if (stuffedCrust) {
            total += STUFFED_CRUST_PRICE;
        }
        return total;
    }
}
