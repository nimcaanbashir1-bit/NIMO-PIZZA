package com.pluralsight.data;

import com.pluralsight.models.Drink;
import com.pluralsight.models.GarlicKnots;
import com.pluralsight.models.Order;
import com.pluralsight.models.OrderItem;
import com.pluralsight.models.Pizza;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.format.DateTimeFormatter;

// ==================== OrderCsvWriter ====================
// Only job: add one line per confirmed order to receipts/orders.csv
// so every order can be looked at together in one file.
public class OrderCsvWriter {

    private static final String FOLDER = "receipts";
    private static final String FILE = FOLDER + "/orders.csv";
    private static final String HEADER = "date|time|pizzas|drinks|garlic_knots|total|receipt_file";

    // ==================== Save ====================
    public boolean appendOrder(Order order) {
        // Make sure the receipts folder exists
        File folder = new File(FOLDER);
        if (!folder.exists()) {
            folder.mkdirs();
        }

        // Only write the header the first time the file is made
        File file = new File(FILE);
        boolean needsHeader = !file.exists() || file.length() == 0;

        try {
            // true = append to the end instead of replacing the file
            BufferedWriter writer = new BufferedWriter(new FileWriter(file, true));
            if (needsHeader) {
                writer.write(HEADER);
                writer.newLine();
            }
            writer.write(toCsvLine(order));
            writer.newLine();
            writer.close();
            System.out.println("Order added to " + FILE);
            return true;
        } catch (IOException e) {
            System.out.println("Could not update the orders file: " + e.getMessage());
            return false;
        }
    }

    // ==================== CSV line ====================
    // Builds: date|time|pizzas|drinks|garlic_knots|total|receipt_file
    private String toCsvLine(Order order) {
        DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("HH:mm:ss");

        // Count how many of each kind of item is on the order
        int pizzas = 0;
        int drinks = 0;
        int knots = 0;
        for (OrderItem item : order.getItems()) {
            if (item instanceof Pizza) {
                pizzas++;
            } else if (item instanceof Drink) {
                drinks++;
            } else if (item instanceof GarlicKnots) {
                knots++;
            }
        }

        return order.getOrderTime().format(dateFormat) + "|"
                + order.getOrderTime().format(timeFormat) + "|"
                + pizzas + "|"
                + drinks + "|"
                + knots + "|"
                + String.format("%.2f", order.getTotal()) + "|"
                + order.getFileName();
    }
}
