package com.inventory.comparators;

import com.inventory.model.Product;

import java.util.Comparator;

public class PriceComparator implements Comparator<Product> {
    public int compare(Product a, Product b) {
        return Double.compare(a.getPrice(), b.getPrice());
    }
}
