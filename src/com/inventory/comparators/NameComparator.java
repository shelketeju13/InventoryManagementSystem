package com.inventory.comparators;

import com.inventory.model.Product;

import java.util.Comparator;

public class NameComparator implements Comparator<Product> {
    public int compare(Product a, Product b) {
        return a.getName().compareToIgnoreCase(b.getName());
    }
}
