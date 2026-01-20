package com.inventory;

import java.util.*;

import com.inventory.comparators.NameComparator;
import com.inventory.comparators.PriceComparator;
import com.inventory.comparators.ValueComparator;

public class InventoryManagementSystem {

    private static HashSet<Product> inventory = new HashSet<>();
    private static LinkedList<Transaction> transactions = new LinkedList<>();
    private static Stack<Transaction> undoStack = new Stack<>();
    private static Queue<Product> lowStockQueue = new LinkedList<>();

    private static final int LOW_STOCK_LIMIT = 10;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== INVENTORY MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Product");
            System.out.println("2. Update Quantity");
            System.out.println("3. View Products (Sorted)");
            System.out.println("4. Search Products");
            System.out.println("5. Low Stock Alerts");
            System.out.println("6. Transaction History");
            System.out.println("7. Inventory Statistics");
            System.out.println("8. Undo Last Update");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addProduct(sc);
                case 2 -> updateQuantity(sc);
                case 3 -> viewSorted(sc);
                case 4 -> searchProduct(sc);
                case 5 -> showLowStock();
                case 6 -> showTransactions(sc);
                case 7 -> showInventoryStatistics(sc);
                case 8 -> undoLast();
                case 9 -> {
                    System.out.println("Exiting system...");
                    return;
                }
                default -> System.out.println("❌ Invalid choice!");
            }
        }
    }

    private static void addProduct(Scanner sc) {
        System.out.println("\n=== ADD NEW PRODUCT ===");
        System.out.print("Enter SKU: ");
        String sku = sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Category: ");
        String category = sc.nextLine();
        System.out.print("Enter Price: ");
        double price = sc.nextDouble();
        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();

        Product p = new Product(sku, name, category, price, qty);
        inventory.add(p);
        transactions.addFirst(new Transaction("ADD", sku, 0, qty));

        if (qty < LOW_STOCK_LIMIT) {
            lowStockQueue.add(p);
            System.out.println("⚠️ Low stock alert for " + sku + "!");
        }

        System.out.println("✅ Product added successfully!");
    }

    private static void updateQuantity(Scanner sc) {
        System.out.print("\nEnter SKU to update: ");
        String sku = sc.nextLine();
        for (Product p : inventory) {
            if (p.getSku().equals(sku)) {
                int oldQty = p.getQuantity();
                System.out.print("Enter new quantity: ");
                int newQty = sc.nextInt();

                p.setQuantity(newQty);
                Transaction t = new Transaction("UPDATE", sku, oldQty, newQty);
                transactions.addFirst(t);
                undoStack.push(t);

                System.out.println("✅ Quantity updated successfully!");
                return;
            }
        }
        System.out.println("❌ Product not found!");
    }

    private static void viewSorted(Scanner sc) {
        System.out.print("\nSort by (sku/price/value/name): ");
        String sort = sc.nextLine();

        TreeSet<Product> sorted;
        switch (sort) {
            case "price" -> sorted = new TreeSet<>(new PriceComparator());
            case "value" -> sorted = new TreeSet<>(new ValueComparator());
            case "name" -> sorted = new TreeSet<>(new NameComparator());
            default -> sorted = new TreeSet<>();
        }

        sorted.addAll(inventory);
        System.out.println("\n=== PRODUCTS SORTED BY " + sort.toUpperCase() + " ===");
        InventoryUtils.printProductHeader();

        for (Product p : sorted) {
            System.out.printf("%-10s %-20s %-15s ₹%-9.2f %-8d ₹%-12.2f%n",
                    p.getSku(), p.getName(), p.getCategory(),
                    p.getPrice(), p.getQuantity(), p.getValue());
        }
    }

    private static void searchProduct(Scanner sc) {
        System.out.print("Enter SKU to search: ");
        String sku = sc.nextLine();
        inventory.stream()
                .filter(p -> p.getSku().equalsIgnoreCase(sku))
                .forEach(p -> System.out.println("Found: " + p.getName()));
    }

    private static void showLowStock() {
        System.out.println("\n=== LOW STOCK ALERTS ===");
        int i = 1;
        for (Product p : inventory) {
            if (p.getQuantity() < LOW_STOCK_LIMIT) {
                System.out.println(i++ + ". " + p.getSku() +
                        " - " + p.getName() +
                        " (Current Stock: " + p.getQuantity() + ")");
            }
        }
    }

    private static void showTransactions(Scanner sc) {
        System.out.print("\nEnter number of transactions to view: ");
        int n = sc.nextInt();
        System.out.println("\n=== LAST " + n + " TRANSACTIONS ===");

        transactions.stream().limit(n).forEach(System.out::println);
    }

    private static void showInventoryStatistics(Scanner sc) {
        System.out.println("\n=== INVENTORY STATISTICS ===");

        int totalProducts = inventory.size();
        double totalValue = 0;

        Map<String, Double> categoryValueMap = new HashMap<>();
        Map<String, Integer> categoryCountMap = new HashMap<>();

        for (Product p : inventory) {
            double value = p.getPrice() * p.getQuantity();
            totalValue += value;

            categoryValueMap.put(
                p.getCategory(),
                categoryValueMap.getOrDefault(p.getCategory(), 0.0) + value
            );

            categoryCountMap.put(
                p.getCategory(),
                categoryCountMap.getOrDefault(p.getCategory(), 0) + 1
            );
        }

        System.out.println("Total Products: " + totalProducts);
        System.out.printf("Total Inventory Value: ₹%.2f%n%n", totalValue);

        System.out.println("Category-wise Breakdown:");

        for (String category : categoryValueMap.keySet()) {
            double catValue = categoryValueMap.get(category);
            int catCount = categoryCountMap.get(category);
            double percentage = (catValue / totalValue) * 100;

            System.out.printf(
                "• %s: %d products, Value: ₹%.2f (%.1f%%)%n",
                category, catCount, catValue, percentage
            );
        }
    }


    private static void undoLast() {
        if (undoStack.isEmpty()) {
            System.out.println("❌ No updates to undo!");
            return;
        }

        Transaction t = undoStack.pop();
        for (Product p : inventory) {
            if (p.getSku().equals(t.toString().split(" ")[1])) {
            	p.setQuantity(t.getOldQty());
                System.out.println("✅ Last update undone!");
                return;
            }
        }
    }
}
