package com.pluralsight.models;

// ==================== Cheese ====================
// Premium topping. Price depends on pizza size.
//            8"     12"    16"
// Cheese    0.75   1.50   2.25
// Extra     0.30   0.60   0.90
public class Cheese extends Topping {

    // ==================== Constructor ====================
    public Cheese(String name, boolean extra) {
        super(name, extra);
    }

    // ==================== Pricing ====================
    @Override
    public double getPrice(int size) {
        double price;
        double extraPrice;

        switch (size) {
            case 8:
                price = 0.75;
                extraPrice = 0.30;
                break;
            case 12:
                price = 1.50;
                extraPrice = 0.60;
                break;
            case 16:
                price = 2.25;
                extraPrice = 0.90;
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