package com.app.food.foodapp;

// Optional imports if using JDBC
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class InventoryDao {

    // JDBC connection info
    private static final String URL = "jdbc:mysql://localhost:3306/foodapp_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "NewStrongPassword123!";

    public static void main(String[] args) {
        InventoryDao idao = new InventoryDao();
        idao.addProduct(1, "Sample Product", "100");
    }

    // Example method to insert a product
    public void addProduct(int id, String name, String price) {
        String sql = "INSERT INTO products(id, name, price) VALUES (?, ?, ?)";

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, price);

            ps.executeUpdate();
            System.out.println("Product inserted successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
