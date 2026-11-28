package com.example.cookie;

import java.util.ArrayList;

public class ProductIO {
    public static ArrayList<Product> getProducts() {
        ArrayList<Product> products = new ArrayList<>();
        products.add(new Product("8601", "86 (the band) - True Life Songs and Pictures", 14.95));
        products.add(new Product("pf01", "Paddlefoot - The first CD", 12.95));
        products.add(new Product("pf02", "Paddlefoot - The second CD", 14.95));
        products.add(new Product("jr01", "Joe Rut - Genuine Wood Grained Finish", 14.95));
        return products;
    }

    public static Product getProduct(String code) {
        if (code == null) {
            return null;
        }
        return switch (code) {
            case "8601" -> new Product("8601", "86 (the band) - True Life Songs and Pictures", 14.95);
            case "pf01" -> new Product("pf01", "Paddlefoot - The first CD", 12.95);
            case "pf02" -> new Product("pf02", "Paddlefoot - The second CD", 14.95);
            case "jr01" -> new Product("jr01", "Joe Rut - Genuine Wood Grained Finish", 14.95);
            default -> null;
        };
    }
}
