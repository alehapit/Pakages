package model;

import util.ProductValidator;

public class Product {
    private String name;
    private double price;   
    private String productCode;
    private int quantity = 0;
    private static int counter = 0;
    private static int totalProducts = 0;
    private static double totalRevenue = 0.0;

    public Product() {
        this.name = "Unknown";
        this.price = 0.0;
        this.productCode = "P-" + String.format("%04d", ++counter);
        totalProducts++;
    }
    public Product(String name, double price) {
        this.name = name;
        this.price = price;
        this.productCode = "P-" + String.format("%04d", ++counter);
        this.quantity = 0;
        totalProducts++;
        totalRevenue += price * quantity;
    }
    public Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.productCode = "P-" + String.format("%04d", ++counter);
        this.quantity = quantity;
        totalProducts++;
        totalRevenue += price * quantity;
        
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        if (ProductValidator.isValidName(name)) {
            this.name = name;
        }
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        if (ProductValidator.isValidPrice(price)) {
            this.price = price;
        }
    }
    public int getQuantity() {
        return quantity;
    }
    public void setQuantity(int quantity) {
        if (ProductValidator.isValidQuantity(quantity)) {
            this.quantity = quantity;
        }
    }

    public double sell(int amount) {
        if (amount > this.quantity || amount <= 0) {
            System.out.println("Not enough stock to sell " + amount + " units of " + name);
            return 0.0;
        }
        this.quantity -= amount;
        double revenue = price * amount;
        totalRevenue += revenue;
        return revenue;
    }
    public int restock(int amount) {
        if (amount <= 0) {
            System.out.println("Restock amount must be positive.");
            return this.quantity;
        }
        this.quantity += amount;
        return this.quantity;
    } 
    public void displayInfo() {
        System.out.println("Product Code: " + productCode);
        System.out.println("Name: " + name);
        System.out.println("Price: $" + price);
        System.out.println("Quantity: " + quantity);
    }
   public static String getTotalProducts() {
        return " Total product: "+ totalProducts;
    }
    public static double getTotalRevenue() {
        return totalRevenue;
    }
    public static String getStoreReport() {
       return "Total Products: " + totalProducts + ", Total Revenue: $" + totalRevenue;
    }
   
}
