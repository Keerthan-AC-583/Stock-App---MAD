package com.example.stockcollegeapp.data;

import java.util.ArrayList;
import java.util.List;

public class FakeDatabase {
    public static String savedName = "Student User";
    public static String savedEmail = "student@bmsce.app";
    public static String savedPassword = "123456";
    public static final List<Product> products = new ArrayList<>();
    private static int nextId = 1;

    static {
        if (products.isEmpty()) {
            products.add(new Product(nextId++, "Laptop", 7, 58500, 52000, "TechNova Distributors", 2));
            products.add(new Product(nextId++, "Mouse", 2, 650, 420, "QuickSupply Hub", 5));
            products.add(new Product(nextId++, "Keyboard", 4, 1450, 980, "Metro Parts Agency", 3));
            products.add(new Product(nextId++, "Monitor", 1, 9200, 7600, "BrightScreen Traders", 1));
            products.add(new Product(nextId++, "USB Cable", 18, 180, 95, "QuickSupply Hub", 8));
        }
    }

    public static void addProduct(String name, int quantity, double price) {
        addProduct(name, quantity, price, price, "Local Distributor");
    }

    public static void addProduct(String name, int quantity, double sellingPrice, double costPrice, String distributorName) {
        products.add(new Product(nextId++, name, quantity, sellingPrice, costPrice, distributorName, 0));
    }

    public static Product getProductById(int id) {
        for (Product p : products) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    public static void deleteProduct(int id) {
        Product target = null;
        for (Product p : products) {
            if (p.getId() == id) {
                target = p;
                break;
            }
        }
        if (target != null) products.remove(target);
    }
}
