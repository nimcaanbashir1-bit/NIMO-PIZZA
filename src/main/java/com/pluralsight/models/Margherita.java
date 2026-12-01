package com.pluralsight.models;

// ==================== Margherita (bonus) ====================
// 12" regular crust, mozzarella, tomatoes, basil, marinara, olive oil
public class Margherita extends SignaturePizza {

    public Margherita() {
        super("Margherita", 12, "Regular");

        addTopping(new Cheese("Mozzarella", false));
        addTopping(new RegularTopping("Tomatoes", false, "Topping"));
        addTopping(new RegularTopping("Basil", false, "Topping"));
        addTopping(new RegularTopping("Marinara", false, "Sauce"));
        addTopping(new RegularTopping("Olive Oil", false, "Sauce"));
    }
}
