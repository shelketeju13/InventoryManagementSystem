package com.inventory.collections;

import com.inventory.model.Product;
import java.util.Collection;

public class InventoryUtils {

    // Generic search method
    public static Product findBySku(Collection<Product> products, String sku) {
        for (Product p : products) {
            if (p.getSku().equalsIgnoreCase(sku)) {
                return p;
            }
        }
        return null;
    }

    // Generic total value calculation
    public static double calculateTotalValue(Collection<Product> products) {
        double total = 0;
        for (Product p : products) {
            total += p.getValue();
        }
        return total;
    }

    // Display header (for formatted output)
    public static void printProductHeader() {
        System.out.println("SKU        Name                 Category        Price      Qty      Value");
        System.out.println("-------------------------------------------------------------------------------------");
    }

    // Display single product (formatted)
    public static void printProduct(Product p) {
        System.out.printf(
            "%-10s %-20s %-15s ₹%-10.2f %-8d ₹%.2f%n",
            p.getSku(),
            p.getName(),
            p.getCategory(),
            p.getPrice(),
            p.getQuantity(),
            p.getValue()
        );
    }
}
