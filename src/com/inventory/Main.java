package com.inventory;

import com.inventory.collections.InventoryManagementSystem;
import com.inventory.model.Product;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        InventoryManagementSystem inventory = new InventoryManagementSystem();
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

            switch (choice) {

                case 1:
                    System.out.println("\n=== ADD NEW PRODUCT ===");
                    System.out.print("Enter SKU: ");
                    String sku = sc.next();

                    System.out.print("Enter Name: ");
                    String name = sc.next();

                    System.out.print("Enter Category: ");
                    String category = sc.next();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Enter Quantity: ");
                    int quantity = sc.nextInt();

                    inventory.addProduct(
                        new Product(sku, name, category, price, quantity)
                    );
                    break;

                case 2:
                    System.out.println("\n=== UPDATE PRODUCT QUANTITY ===");
                    System.out.print("Enter SKU to update: ");
                    String updateSku = sc.next();

                    System.out.print("Enter new quantity: ");
                    int newQty = sc.nextInt();

                    inventory.updateQuantity(updateSku, newQty);
                    break;

                case 3:
                    System.out.print("\nSort by (sku/price/name/value): ");
                    String sortType = sc.next();
                    inventory.viewProductsSorted(sortType);
                    break;

                case 4:
                    System.out.print("\nEnter SKU to search: ");
                    String searchSku = sc.next();
                    inventory.searchProduct(searchSku);
                    break;

                case 5:
                    inventory.showLowStockAlerts();
                    break;

                case 6:
                    System.out.print("\nEnter number of transactions to view: ");
                    int n = sc.nextInt();
                    inventory.showTransactions(n);
                    break;

                case 7:
                    inventory.showInventoryStatistics();
                    break;

                case 8:
                    inventory.undoLastUpdate();
                    break;

                case 9:
                    System.out.println("Exiting Inventory Management System...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("❌ Invalid choice! Try again.");
            }
        }
    }
}
