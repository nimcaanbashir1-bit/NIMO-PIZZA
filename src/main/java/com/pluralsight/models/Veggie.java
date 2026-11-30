package com.pluralsight.models;

// ==================== Veggie (bonus) ====================
// 8" regular crust, bell peppers, spinach, olives, onions, marinara, mozzarella
public class Veggie extends SignaturePizza {

    public Veggie() {
        super("Veggie", 8, "Regular");

        addTopping(new Cheese("Mozzarella", false));
        addTopping(new RegularTopping("Bell Peppers", false, "Topping"));
        addTopping(new RegularTopping("Spinach", false, "Topping"));
        addTopping(new RegularTopping("Olives", false, "Topping"));
        addTopping(new RegularTopping("Onions", false, "Topping"));
        addTopping(new RegularTopping("Marinara", false, "Sauce"));
    }
}
