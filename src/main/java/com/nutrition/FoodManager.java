package com.nutrition;

import java.sql.*;
import java.util.ArrayList;

public class FoodManager {

    public void addFood(Food food) {

        String sql = "INSERT INTO food_items " +
                "(food_name, calories, protein, carbohydrates, fats) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, food.getFoodName());
            ps.setDouble(2, food.getCalories());
            ps.setDouble(3, food.getProtein());
            ps.setDouble(4, food.getCarbohydrates());
            ps.setDouble(5, food.getFats());

            ps.executeUpdate();

            System.out.println("Food Added Successfully!");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void displayFoods() {

        String sql = "SELECT * FROM food_items";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\n----- FOOD LIST -----");

            while (rs.next()) {

                System.out.println("ID: " + rs.getInt("food_id"));
                System.out.println("Name: " + rs.getString("food_name"));
                System.out.println("Calories: " + rs.getDouble("calories"));
                System.out.println("Protein: " + rs.getDouble("protein"));
                System.out.println("Carbs: " + rs.getDouble("carbohydrates"));
                System.out.println("Fats: " + rs.getDouble("fats"));

                System.out.println("----------------------");
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Search Food By ID
    public Food searchFood(int id) {

        String sql = "SELECT * FROM food_items WHERE food_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Food(
                            rs.getInt("food_id"),
                            rs.getString("food_name"),
                            rs.getDouble("calories"),
                            rs.getDouble("protein"),
                            rs.getDouble("carbohydrates"),
                            rs.getDouble("fats")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }

        return null;
    }

    // Delete Food
    public void deleteFood(int id) {

        String sql = "DELETE FROM food_items WHERE food_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Food Deleted Successfully!");
            } else {
                System.out.println("Food Not Found!");
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
