package com.nutrition;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;

public class DailyRecord {

    private int foodId;
    private double quantity;
    private double calories;
    private double protein;
    private double carbohydrates;
    private double fats;

    public DailyRecord(Food food, double quantity) {

        this.foodId = food.getFoodId();
        this.quantity = quantity;

        this.calories = food.getCalories() * quantity / 100;
        this.protein = food.getProtein() * quantity / 100;
        this.carbohydrates = food.getCarbohydrates() * quantity / 100;
        this.fats = food.getFats() * quantity / 100;
    }

    public void saveRecord() {

        String sql = "INSERT INTO daily_records " +
                "(food_id, consumption_date, quantity, calories, protein, carbohydrates, fats) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, foodId);
            ps.setDate(2, Date.valueOf(LocalDate.now()));
            ps.setDouble(3, quantity);
            ps.setDouble(4, calories);
            ps.setDouble(5, protein);
            ps.setDouble(6, carbohydrates);
            ps.setDouble(7, fats);

            ps.executeUpdate();

            System.out.println("Daily Food Record Saved Successfully!");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
