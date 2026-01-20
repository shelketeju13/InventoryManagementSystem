package com.inventory.model;

public class Product implements Comparable<Product> {
    private String sku;
    private String name;
    private String category;
    private double price;
    private int quantity;

    public Product(String sku, String name, String category, double price, int quantity) {
        this.sku = sku;
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }

    public String getSku() { 
    	return sku;
    }
    public String getName() { 
    	return name; 
    }
    public String getCategory() {
    	return category;
    }
    public double getPrice() {
    	return price;
    }
    public int getQuantity() { 
    	return quantity; 
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getValue() {
        return price * quantity;
    }

    @Override
    public int compareTo(Product p) {
        return this.sku.compareTo(p.sku);
    }
}
