package com.pluralsight.models;

// ==================== Meat ====================
// Premium topping. Price depends on pizza size.
//            8"     12"    16"
// Meat      1.00   2.00   3.00
// Extra     0.50   1.00   1.50
public class Meat extends Topping {

    // ==================== Constructor ====================
    public Meat(String name, boolean extra) {
        super(name, extra);
    }

    // ==================== Pricing ====================
    @Override
    public double getPrice(int size) {
        double price;
        double extraPrice;

        switch (size) {
            case 8:
                price = 1.00;
                extraPrice = 0.50;
                break;
            case 12:
                price = 2.00;
                extraPrice = 1.00;
                break;
            case 16:
                price = 3.00;
                extraPrice = 1.50;
                break;
            default:
                return 0;
        }

        if (isExtra()) {
            price += extraPrice;
        }
        return price;
    }
}
