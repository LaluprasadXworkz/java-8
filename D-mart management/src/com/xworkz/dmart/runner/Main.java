package com.xworkz.dmart.runner;

import com.xworkz.dmart.Dto.Product;

import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        ArrayList<Product> productList = new ArrayList<Product>();

        Product product1 = new Product(1, "Laptop", 75000.0, "Dell", "Electronics");
        Product product2 = new Product(2, "Mobile", 25000.0, "Samsung", "Electronics");
        Product product3 = new Product(3, "Tablet", 45000.0, "Apple", "Electronics");
        Product product4 = new Product(4, "Headphones", 5000.0, "Sony", "Accessories");
        Product product5 = new Product(5, "Watch", 15000.0, "Fitbit", "Wearables");
        Product product6 = new Product(6, "Camera", 35000.0, "Canon", "Electronics");
        Product product7 = new Product(7, "Printer", 12000.0, "HP", "Electronics");
        Product product8 = new Product(8, "Monitor", 22000.0, "LG", "Electronics");
        Product product9 = new Product(9, "Keyboard", 2500.0, "Logitech", "Accessories");
        Product product10 = new Product(10, "Mouse", 1500.0, "Dell", "Accessories");

        productList.add(product1);
        productList.add(product4);
        productList.add(product6);
        productList.add(product2);
        productList.add(product5);
        productList.add(product5);
        productList.add(product7);
        productList.add(product8);
        productList.add(product9);
        productList.add(product10);

        System.out.println("Total Products: " + productList.size());

        Collections.sort(productList);
        for(Product p:productList) {
            System.out.println(p);
        }
    }
}
