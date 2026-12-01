package com.pluralsight.models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

// ==================== Order ====================
// Holds everything the customer is buying. Because Pizza, Drink and
// GarlicKnots all implement OrderItem, they all fit in ONE list.
public class Order {

    // ==================== Fields ====================
    private ArrayList<OrderItem> items;
    private LocalDateTime orderTime;

    // ==================== Constructor ====================
    public Order() {
        this.items = new ArrayList<>();
        this.orderTime = LocalDateTime.now();
    }

    // ==================== Items ====================
    public void addItem(OrderItem item) {
        items.add(item); // added to the end, so newest shows last
    }

    public ArrayList<OrderItem> getItems() {
        return items;
    }

    public LocalDateTime getOrderTime() {
        return orderTime;
    }

    // ==================== Total ====================
    public double getTotal() {
        double total = 0;
        for (OrderItem item : items) {
            total += item.getPrice(); // works for any kind of OrderItem
        }
        return total;
    }

    // ==================== Validation ====================
    // Rule: 0 pizzas is OK only if there is a drink or garlic knots.
    // The only things that can be on an order are pizzas, drinks and
    // garlic knots, so an order breaks the rule only when it is empty.
    public boolean isValid() {
        return !items.isEmpty();
    }

    // ==================== Receipt text ====================
    public String getFileName() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
        return orderTime.format(formatter) + ".txt";
    }

    public String getDetails() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm a");

        StringBuilder sb = new StringBuilder();
        sb.append("========== PIZZA-licious ==========\n");
        sb.append("Order time: ").append(orderTime.format(formatter)).append("\n");
        sb.append("-----------------------------------\n");

        int number = 1;
        for (OrderItem item : items) {
            sb.append(number).append(") ").append(item.getDescription()).append("\n");
            number++;
        }

        sb.append("-----------------------------------\n");
        sb.append(String.format("TOTAL: $%.2f%n", getTotal()));
        sb.append("===================================\n");
        return sb.toString();
    }
}
