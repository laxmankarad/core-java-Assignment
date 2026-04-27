package com.demo;

import java.sql.*;
import java.util.*;

public class ProductJDBC {

    static final String URL = "jdbc:mysql://localhost:3306/testdb";
    static final String USER = "root";
    static final String PASS = "root";

    public static void createTable(Connection con) throws Exception {
        String sql = "CREATE TABLE IF NOT EXISTS product(" +
                     "id INT PRIMARY KEY," +
                     "name VARCHAR(50)," +
                     "price DOUBLE," +
                     "qty INT)";
        Statement st = con.createStatement();
        st.execute(sql);
    }
    public static void addProduct(Connection con, Scanner sc) throws Exception {
        String sql = "INSERT INTO product VALUES(?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);

        System.out.print("Enter id: ");
        ps.setInt(1, sc.nextInt());
        sc.nextLine();

        System.out.print("Enter name: ");
        ps.setString(2, sc.nextLine());

        System.out.print("Enter price: ");
        ps.setDouble(3, sc.nextDouble());

        System.out.print("Enter qty: ");
        ps.setInt(4, sc.nextInt());

        ps.executeUpdate();
        System.out.println("Product added.");
    }

    // Delete product
    public static void deleteProduct(Connection con, Scanner sc) throws Exception {
        String sql = "DELETE FROM product WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);

        System.out.print("Enter id to delete: ");
        ps.setInt(1, sc.nextInt());

        int rows = ps.executeUpdate();
        System.out.println(rows > 0 ? "Deleted." : "Not found.");
    }

    // Update product
    public static void updateProduct(Connection con, Scanner sc) throws Exception {
        String sql = "UPDATE product SET name=?, price=?, qty=? WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);

        System.out.print("Enter id to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter new name: ");
        ps.setString(1, sc.nextLine());

        System.out.print("Enter new price: ");
        ps.setDouble(2, sc.nextDouble());

        System.out.print("Enter new qty: ");
        ps.setInt(3, sc.nextInt());

        ps.setInt(4, id);

        int rows = ps.executeUpdate();
        System.out.println(rows > 0 ? "Updated." : "Not found.");
    }
    public static void displayAll(Connection con) throws Exception {
        String sql = "SELECT * FROM product";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        System.out.println("\nAll Products:");
        while (rs.next()) {
            System.out.println(rs.getInt("id") + " " +
                               rs.getString("name") + " " +
                               rs.getDouble("price") + " " +
                               rs.getInt("qty"));
        }
    }

    // Display by ID
    public static void displayById(Connection con, Scanner sc) throws Exception {
        String sql = "SELECT * FROM product WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);

        System.out.print("Enter id: ");
        ps.setInt(1, sc.nextInt());

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println(rs.getInt("id") + " " +
                               rs.getString("name") + " " +
                               rs.getDouble("price") + " " +
                               rs.getInt("qty"));
        } else {
            System.out.println("Product not found.");
        }
    }

    // Display qty > given
    public static void displayQtyGreater(Connection con, Scanner sc) throws Exception {
        String sql = "SELECT * FROM product WHERE qty > ?";
        PreparedStatement ps = con.prepareStatement(sql);

        System.out.print("Enter qty: ");
        ps.setInt(1, sc.nextInt());

        ResultSet rs = ps.executeQuery();

        System.out.println("\nProducts with qty greater:");
        while (rs.next()) {
            System.out.println(rs.getInt("id") + " " +
                               rs.getString("name") + " " +
                               rs.getDouble("price") + " " +
                               rs.getInt("qty"));
        }
    }

    public static void main(String[] args) {

        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             Scanner sc = new Scanner(System.in)) {

            createTable(con);

            int choice;
            do {
                System.out.println("\n1.Add 2.Delete 3.Update 4.Display All");
                System.out.println("5.Display by ID 6.Display qty > value 7.Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1: addProduct(con, sc); break;
                    case 2: deleteProduct(con, sc); break;
                    case 3: updateProduct(con, sc); break;
                    case 4: displayAll(con); break;
                    case 5: displayById(con, sc); break;
                    case 6: displayQtyGreater(con, sc); break;
                    case 7: System.out.println("Exit"); break;
                    default: System.out.println("Invalid choice");
                }

            } while (choice != 7);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
