package com.inventory.model;

import java.util.Date;

public class Transaction {
    private String type;
    private String sku;
    private String description;
    private Date date;

    public Transaction(String type, String sku, String description) {
        this.type = type;
        this.sku = sku;
        this.description = description;
        this.date = new Date();
    }

    @Override
    public String toString() {
        return type + ": " + description + " at " + date;
    }
}
