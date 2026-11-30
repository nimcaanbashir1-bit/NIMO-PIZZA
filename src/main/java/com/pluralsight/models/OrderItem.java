package com.pluralsight.models;

// ==================== OrderItem ====================
// Anything that can go on an order (Pizza, Drink, GarlicKnots)
// must be able to give a price and a description.
// This lets Order keep ONE list of different kinds of items.
public interface OrderItem {

    double getPrice();

    String getDescription();
}
