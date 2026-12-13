package com.nutrition;

public class Food {

    private int foodId;
    private String foodName;
    private double calories;
    private double protein;
    private double carbohydrates;
    private double fats;

    // Constructor
    public Food(int foodId, String foodName,
                double calories, double protein,
                double carbohydrates, double fats) {

        this.foodId = foodId;
        this.foodName = foodName;
        this.calories = calories;
        this.protein = protein;
        this.carbohydrates = carbohydrates;
        this.fats = fats;
    }

    // Getters
    public int getFoodId() {
        return foodId;
    }

    public String getFoodName() {
        return foodName;
    }

    public double getCalories() {
        return calories;
    }

    public double getProtein() {
        return protein;
    }

    public double getCarbohydrates() {
        return carbohydrates;
    }

    public double getFats() {
        return fats;
    }

    // Setters
    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    public void setCalories(double calories) {
        this.calories = calories;
    }

    public void setProtein(double protein) {
        this.protein = protein;
    }

    public void setCarbohydrates(double carbohydrates) {
        this.carbohydrates = carbohydrates;
    }

    public void setFats(double fats) {
        this.fats = fats;
    }

    // Display Food Details
    public void displayFood() {

        System.out.println("Food ID: " + foodId);
        System.out.println("Food Name: " + foodName);
        System.out.println("Calories: " + calories);
        System.out.println("Protein: " + protein + "g");
        System.out.println("Carbohydrates: " + carbohydrates + "g");
        System.out.println("Fats: " + fats + "g");
    }
}
