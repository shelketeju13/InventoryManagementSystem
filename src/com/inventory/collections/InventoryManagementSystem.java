package com.inventory.collections;

import com.inventory.model.Product;
import com.inventory.model.Transaction;
import com.inventory.comparators.*;

import java.util.*;

public class InventoryManagementSystem {

    // ===== COLLECTIONS USED =====
    private HashSet<Product> products;                 // Unique SKU
    private LinkedList<Transaction> transactions;      // Transaction history
    private Stack<Product> undoStack;                  // Undo operations
    private Queue<Product> lowStockQueue;              // Low stock alerts

    public InventoryManagementSystem() {
        products = new HashSet<>();
        transactions = new LinkedList<>();
        undoStack = new Stack<>();
        lowStockQueue = new LinkedList<>();
    }

    // ================= ADD PRODUCT =================
    public void addProduct(Product product) {

        if (products.add(product)) {
            transactions.addFirst(
                new Transaction(
                    "ADD",
                    product.getSku(),
                    product.getSku() + " - " + product.getName() +
                    " (Qty: " + product.getQuantity() + ")"
                )
            );

            System.out.println("✅ Product added successfully!");

            if (product.getQuantity() < 10) {
                lowStockQueue.offer(product);
                System.out.println("⚠️ Low stock alert for " + product.getSku() + "!");
            }
        } else {
            System.out.println("❌ Product with same SKU already exists!");
        }
    }

    // ================= UPDATE QUANTITY =================
    public void updateQuantity(String sku, int newQuantity) {

        Product product = InventoryUtils.findBySku(products, sku);

        if (product == null) {
            System.out.println("❌ Product not found!");
            return;
        }

        // Push old state for undo
        undoStack.push(
            new Product(
                product.getSku(),
                product.getName(),
                product.getCategory(),
                product.getPrice(),
                product.getQuantity()
            )
        );

        int oldQty = product.getQuantity();
        product.setQuantity(newQuantity);

        transactions.addFirst(
            new Transaction(
                "UPDATE",
                sku,
                sku + " - Quantity changed from " + oldQty + " to " + newQuantity
            )
        );

        System.out.println("✅ Quantity updated successfully!");

        if (newQuantity < 10) {
            lowStockQueue.offer(product);
            System.out.println("⚠️ Low stock alert for " + sku + "!");
        }
    }

    // ================= VIEW SORTED PRODUCTS =================
    public void viewProductsSorted(String sortBy) {

        TreeSet<Product> sortedSet;

        switch (sortBy.toLowerCase()) {
            case "price":
                sortedSet = new TreeSet<>(new PriceComparator());
                break;
            case "name":
                sortedSet = new TreeSet<>(new NameComparator());
                break;
            case "value":
                sortedSet = new TreeSet<>(new ValueComparator());
                break;
            default:
                sortedSet = new TreeSet<>(); // SKU (Comparable)
        }

        sortedSet.addAll(products);

        System.out.println("\n=== PRODUCTS SORTED BY " + sortBy.toUpperCase() + " ===");
        InventoryUtils.printProductHeader();

        for (Product p : sortedSet) {
            InventoryUtils.printProduct(p);
        }
    }

    // ================= SEARCH PRODUCT =================
    public void searchProduct(String sku) {

        Product product = InventoryUtils.findBySku(products, sku);

        if (product == null) {
            System.out.println("❌ Product not found!");
            return;
        }

        System.out.println("\n=== PRODUCT FOUND ===");
        InventoryUtils.printProductHeader();
        InventoryUtils.printProduct(product);
    }

    // ================= LOW STOCK ALERTS =================
    public void showLowStockAlerts() {

        System.out.println("\n=== LOW STOCK ALERTS ===");
        System.out.println("Items with stock less than 10:");

        if (lowStockQueue.isEmpty()) {
            System.out.println("No low stock items.");
            return;
        }

        int count = 1;
        for (Product p : lowStockQueue) {
            System.out.println(
                count++ + ". " + p.getSku() + " - " +
                p.getName() + " (Current Stock: " + p.getQuantity() + ")"
            );
        }
    }

    // ================= TRANSACTION HISTORY =================
    public void showTransactions(int limit) {

        System.out.println("\n=== LAST " + limit + " TRANSACTIONS ===");

        int count = 0;
        for (Transaction t : transactions) {
            if (count++ == limit) break;
            System.out.println(t);
        }
    }

    // ================= INVENTORY STATISTICS =================
    public void showInventoryStatistics() {

        System.out.println("\n=== INVENTORY STATISTICS ===");

        double totalValue = InventoryUtils.calculateTotalValue(products);

        System.out.println("Total Products: " + products.size());
        System.out.printf("Total Inventory Value: ₹%.2f%n", totalValue);
    }

    // ================= UNDO LAST UPDATE =================
    public void undoLastUpdate() {

        if (undoStack.isEmpty()) {
            System.out.println("❌ No operation to undo!");
            return;
        }

        Product previousState = undoStack.pop();
        Product current = InventoryUtils.findBySku(products, previousState.getSku());

        if (current != null) {
            current.setQuantity(previousState.getQuantity());
            System.out.println("✅ Last update undone!");
            System.out.println(
                "Quantity for " + current.getSku() +
                " reverted to " + current.getQuantity()
            );
        }
    }
}
