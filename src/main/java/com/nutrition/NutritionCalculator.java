
package com.nutrition;

public class NutritionCalculator {

    public double calculateCalories(Food food, double quantity) {
        return (food.getCalories() * quantity) / 100;
    }

    public double calculateProtein(Food food, double quantity) {
        return (food.getProtein() * quantity) / 100;
    }

    public double calculateCarbs(Food food, double quantity) {
        return (food.getCarbohydrates() * quantity) / 100;
    }

    public double calculateFats(Food food, double quantity) {
        return (food.getFats() * quantity) / 100;
    }

    public void displayNutrition(Food food, double quantity) {

        System.out.println("\n===== NUTRITION DETAILS =====");

        System.out.println("Food: " + food.getFoodName());
        System.out.println("Quantity: " + quantity + " grams");

        System.out.println("Calories: " +
                calculateCalories(food, quantity) + " kcal");

        System.out.println("Protein: " +
                calculateProtein(food, quantity) + " g");

        System.out.println("Carbohydrates: " +
                calculateCarbs(food, quantity) + " g");

        System.out.println("Fats: " +
                calculateFats(food, quantity) + " g");
    }
}
