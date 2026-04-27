package com.demo;

import java.util.*;

class Product {
 int id;
 String name;
 double price;
 int qty;

 public Product(int id, String name, double price, int qty) {
     this.id = id;
     this.name = name;
     this.price = price;
     this.qty = qty;
 }

 public String toString() {
     return id + ". " + name + " - ₹" + price + " (Stock: " + qty + ")";
 }
}
class CartService {

 static ArrayList<Product> productList = new ArrayList<>();
 static HashMap<String, List<Product>> userCart = new HashMap<>();

 static {
     productList.add(new Product(1, "Shoes", 3000, 10));
     productList.add(new Product(2, "Shirt", 1500, 20));
     productList.add(new Product(3, "Bag", 2000, 15));
     productList.add(new Product(4, "Watch", 2500, 8));
     productList.add(new Product(5, "Mobile", 15000, 5));
     productList.add(new Product(6, "Laptop", 50000, 3));
     productList.add(new Product(7, "Headphones", 1200, 25));
     productList.add(new Product(8, "Keyboard", 800, 30));
     productList.add(new Product(9, "Mouse", 500, 40));
     productList.add(new Product(10, "Jacket", 3500, 12));
 }

 public static void displayProducts() {
     System.out.println("\nAvailable Products:");
     for (Product p : productList) {
         System.out.println(p);
     }
 }
 public static void buyProduct(Scanner sc) {
     System.out.print("Enter username: ");
     String username = sc.nextLine();

     displayProducts();

     System.out.print("Enter product ID: ");
     int pid = sc.nextInt();

     Product selected = null;
     for (Product p : productList) {
         if (p.id == pid) {
             selected = p;
             break;
         }
     }

     if (selected == null) {
         System.out.println("Invalid product!");
         return;
     }

     System.out.print("Enter quantity: ");
     int qty = sc.nextInt();
     sc.nextLine();

     if (qty > selected.qty) {
         System.out.println("Insufficient stock!");
         return;
     }

     double amount = qty * selected.price;
     System.out.println("Amount = ₹" + amount);

     selected.qty -= qty;

     Product cartItem = new Product(selected.id, selected.name, selected.price, qty);

     userCart.putIfAbsent(username, new ArrayList<>());
     userCart.get(username).add(cartItem);

     System.out.println("Added to cart.");
 }
 public static void deliverCart(Scanner sc) {
     if (userCart.isEmpty()) {
         System.out.println("No carts available.");
         return;
     }

     System.out.println("\nUsers with carts:");
     for (String user : userCart.keySet()) {
         System.out.println(user);
     }

     System.out.print("Enter username: ");
     String username = sc.nextLine();

     if (!userCart.containsKey(username)) {
         System.out.println("User not found!");
         return;
     }

     List<Product> cart = userCart.get(username);

     double total = 0;
     System.out.println("\n--- BILL ---");
     for (Product p : cart) {
         double amt = p.price * p.qty;
         total += amt;
         System.out.println(p.name + " x " + p.qty + " = ₹" + amt);
     }
     System.out.println("Total = ₹" + total);

     System.out.print("Do you want to deliver (y/n): ");
     char ch = sc.next().charAt(0);
     sc.nextLine();

     if (ch == 'y' || ch == 'Y') {
         System.out.println("Order delivered!");
         userCart.remove(username); // delete cart
     } else {
         System.out.println("Returning to menu...");
     }
 }

 public static void main(String[] args) {

     Scanner sc = new Scanner(System.in);
     int choice;

     do {
         System.out.println("\n1. Buy Products");
         System.out.println("2. Send Delivery of Cart");
         System.out.println("3. Exit");

         System.out.print("Enter choice: ");
         choice = sc.nextInt();
         sc.nextLine();

         switch (choice) {
             case 1:
                 CartService.buyProduct(sc);
                 break;

             case 2:
                 CartService.deliverCart(sc);
                 break;

             case 3:
                 System.out.println("Thank you!");
                 break;

             default:
                 System.out.println("Invalid choice!");
         }

     } while (choice != 3);

     sc.close();
 }
}