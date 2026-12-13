package com.nutrition;

public class NutritionCalculator {

    // Validate Food and Quantity
    private void validateInput(Food food, double quantity) {

        if (food == null) {
            throw new IllegalArgumentException(
                    "Food details cannot be null!"
            );
        }

        if (!Double.isFinite(quantity) || quantity <= 0) {
            throw new IllegalArgumentException(
                    "Quantity must be a valid positive number!"
            );
        }

        if (food.getCalories() < 0 ||
                food.getProtein() < 0 ||
                food.getCarbohydrates() < 0 ||
                food.getFats() < 0) {
            throw new IllegalArgumentException(
                    "Nutrition values cannot be negative!"
            );
        }
    }

    // Calculate Calories
    public double calculateCalories(Food food, double quantity) {
        validateInput(food, quantity);
        return (food.getCalories() * quantity) / 100;
    }

    // Calculate Protein
    public double calculateProtein(Food food, double quantity) {
        validateInput(food, quantity);
        return (food.getProtein() * quantity) / 100;
    }

    // Calculate Carbohydrates
    public double calculateCarbs(Food food, double quantity) {
        validateInput(food, quantity);
        return (food.getCarbohydrates() * quantity) / 100;
    }

    // Calculate Fats
    public double calculateFats(Food food, double quantity) {
        validateInput(food, quantity);
        return (food.getFats() * quantity) / 100;
    }

    // Display Nutrition Details
    public void displayNutrition(Food food, double quantity) {

        try {
            validateInput(food, quantity);

            System.out.println("\n===== NUTRITION DETAILS =====");

            System.out.println("Food: " + food.getFoodName());
            System.out.println("Quantity: " + quantity + " grams");

            System.out.printf("Calories: %.2f kcal%n",
                    calculateCalories(food, quantity));

            System.out.printf("Protein: %.2f g%n",
                    calculateProtein(food, quantity));

            System.out.printf("Carbohydrates: %.2f g%n",
                    calculateCarbs(food, quantity));

            System.out.printf("Fats: %.2f g%n",
                    calculateFats(food, quantity));

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
