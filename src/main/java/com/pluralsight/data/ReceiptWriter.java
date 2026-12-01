package com.pluralsight.data;

import com.pluralsight.models.Order;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

// ==================== ReceiptWriter ====================
// Only job: save an order to receipts/yyyyMMdd-HHmmss.txt
public class ReceiptWriter {

    private static final String FOLDER = "receipts";

    // ==================== Save ====================
    public boolean saveReceipt(Order order) {
        // Make sure the receipts folder exists
        File folder = new File(FOLDER);
        if (!folder.exists()) {
            folder.mkdirs();
        }

        String path = FOLDER + "/" + order.getFileName();

        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(path));
            writer.write(order.getDetails());
            writer.close();
            System.out.println("Receipt saved to " + path);
            return true;
        } catch (IOException e) {
            System.out.println("Could not save the receipt: " + e.getMessage());
            return false;
        }
    }
}
