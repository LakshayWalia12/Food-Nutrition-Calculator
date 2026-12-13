package com.nutrition;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TargetManager {

    public void setTargets(double calories, double protein,
                           double carbohydrates, double fats) {

        String sql = "INSERT INTO daily_targets " +
                "(target_id, calories, protein, carbohydrates, fats) " +
                "VALUES (1, ?, ?, ?, ?) " +
                "ON DUPLICATE KEY UPDATE " +
                "calories = VALUES(calories), " +
                "protein = VALUES(protein), " +
                "carbohydrates = VALUES(carbohydrates), " +
                "fats = VALUES(fats)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, calories);
            ps.setDouble(2, protein);
            ps.setDouble(3, carbohydrates);
            ps.setDouble(4, fats);

            ps.executeUpdate();

            System.out.println("Daily Targets Saved Successfully!");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void displayTargets() {

        String sql = "SELECT * FROM daily_targets WHERE target_id = 1";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                System.out.println("\n===== DAILY NUTRITION TARGETS =====");

                System.out.println("Calories: " + rs.getDouble("calories") + " kcal");
                System.out.println("Protein: " + rs.getDouble("protein") + " g");
                System.out.println("Carbohydrates: " + rs.getDouble("carbohydrates") + " g");
                System.out.println("Fats: " + rs.getDouble("fats") + " g");
            } else {
                System.out.println("No Daily Targets Set Yet!");
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void displayDailySummary() {

        String targetSql =
                "SELECT * FROM daily_targets WHERE target_id = 1";

        String recordSql =
                "SELECT COALESCE(SUM(calories), 0) AS total_calories, " +
                        "COALESCE(SUM(protein), 0) AS total_protein, " +
                        "COALESCE(SUM(carbohydrates), 0) AS total_carbs, " +
                        "COALESCE(SUM(fats), 0) AS total_fats " +
                        "FROM daily_records WHERE consumption_date = CURDATE()";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement targetPs = con.prepareStatement(targetSql);
             ResultSet targetRs = targetPs.executeQuery();
             PreparedStatement recordPs = con.prepareStatement(recordSql);
             ResultSet recordRs = recordPs.executeQuery()) {

            if (!targetRs.next()) {
                System.out.println("Please set your daily targets first!");
                return;
            }

            recordRs.next();

            double calories = recordRs.getDouble("total_calories");
            double protein = recordRs.getDouble("total_protein");
            double carbs = recordRs.getDouble("total_carbs");
            double fats = recordRs.getDouble("total_fats");

            System.out.println("\n===== TODAY'S NUTRITION SUMMARY =====");

            showComparison("Calories", calories,
                    targetRs.getDouble("calories"), "kcal");

            showComparison("Protein", protein,
                    targetRs.getDouble("protein"), "g");

            showComparison("Carbohydrates", carbs,
                    targetRs.getDouble("carbohydrates"), "g");

            showComparison("Fats", fats,
                    targetRs.getDouble("fats"), "g");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void showComparison(String name, double consumed,
                                double target, String unit) {

        System.out.printf("%n%s:%n", name);
        System.out.printf("Consumed: %.2f %s%n", consumed, unit);
        System.out.printf("Target: %.2f %s%n", target, unit);

        double remaining = target - consumed;

        if (remaining > 0) {
            System.out.printf("Remaining: %.2f %s%n", remaining, unit);
        } else {
            System.out.printf("Target exceeded by: %.2f %s%n",
                    Math.abs(remaining), unit);
        }
    }
}
