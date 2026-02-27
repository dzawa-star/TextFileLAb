/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */

import java.io.FileReader;
import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.ArrayList;

public class QuickCartFilePractice {
 
        // Reads each line from items.txt and stores them in a list
    public static ArrayList<String> readItemsFromFile() {
        ArrayList<String> items = new ArrayList<>();

        try {
            // BufferedReader lets us read the file line by line
            BufferedReader reader = new BufferedReader(new FileReader("items.txt"));
            String line;

            // Read until the end of the file
            while ((line = reader.readLine()) != null) {
                items.add(line);  // Add each item line to the list
            }

            reader.close(); // Always close files after reading
        } catch (IOException e) {
            System.out.println("Error reading items.txt");
        }

        return items;
    }

    // Writes a receipt message to receipt.txt
    public static void writeReceiptToFile(String message) {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("receipt.txt"));

            writer.write(message);  // Write the entire receipt
            writer.close();         // Save and close the file

            System.out.println("Receipt successfully written to receipt.txt");
        } catch (IOException e) {
            System.out.println("Error writing receipt.txt");
        }
    }

    // Extracts the price from a line like "Milk,80"
    public static double parsePrice(String line) {
        String[] parts = line.split(",");    // Split item and price
        return Double.parseDouble(parts[1]); // Convert price to double
    }

    // Extracts the item name from a line
    public static String parseName(String line) {
        String[] parts = line.split(",");
        return parts[0];
    }
    
    // Calculates discount based on total
    public static double applyDiscount(double total) {
        if (total > 1000) {
            return total * 0.10; // 10% discount
        } else if (total > 500) {
            return total * 0.05; // 5% discount
        } else {
            return 0; // no discount
        }
    }
    
    public static void main(String[] args) {

        // Load item lines from items.txt
        ArrayList<String> items = readItemsFromFile();
        double subtotal = 0;

        System.out.println("Checkout Summary:");

         // Display each item and sum subtotal
        for (String item : items) {
            double price = parsePrice(item);
            String name = parseName(item);
            System.out.println(name + " - Php " + String.format("%.2f", price));
            subtotal += price;
        }

        // Calculate discount and total after discount
        double discount = applyDiscount(subtotal);
        double totalAfterDiscount = subtotal - discount;

        System.out.println("Subtotal: Php " + String.format("%.2f", subtotal));
        System.out.println("Discount applied: Php " + String.format("%.2f", discount));
        System.out.println("Total after discount: Php " + String.format("%.2f", totalAfterDiscount));

        // Build receipt text
        String receipt = "QuickCart Receipt\n"
                        + "-------------------\n";
        for (String item : items) {
            receipt += parseName(item) + " - Php " + String.format("%.2f", parsePrice(item)) + "\n";
        }
        receipt += "-------------------\n";
        receipt += "Subtotal: Php " + String.format("%.2f", subtotal) + "\n";
        receipt += "Discount applied: Php " + String.format("%.2f", discount) + "\n";
        receipt += "Total after discount: Php " + String.format("%.2f", totalAfterDiscount) + "\n";

        // Write receipt to file
        writeReceiptToFile(receipt);
    }
}