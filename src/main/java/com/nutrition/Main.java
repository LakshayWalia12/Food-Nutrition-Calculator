package com.nutrition;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        FoodManager manager = new FoodManager();
        NutritionCalculator calculator = new NutritionCalculator();
        TargetManager targetManager = new TargetManager();

        int choice;

        do {
            System.out.println("\n===== FOOD NUTRITION CALCULATOR =====");
            System.out.println("1. Add Food");
            System.out.println("2. View All Foods");
            System.out.println("3. Search Food");
            System.out.println("4. Delete Food");
            System.out.println("5. Calculate Nutrition and Save Record");
            System.out.println("6. Set Daily Nutrition Targets");
            System.out.println("7. View Daily Nutrition Targets");
            System.out.println("8. View Today's Nutrition Summary");
            System.out.println("9. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1: {
                    System.out.print("Enter food name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter calories per 100g: ");
                    double calories = sc.nextDouble();

                    System.out.print("Enter protein per 100g: ");
                    double protein = sc.nextDouble();

                    System.out.print("Enter carbohydrates per 100g: ");
                    double carbs = sc.nextDouble();

                    System.out.print("Enter fats per 100g: ");
                    double fats = sc.nextDouble();

                    if (calories < 0 || protein < 0 ||
                            carbs < 0 || fats < 0) {
                        System.out.println("Nutritional values cannot be negative!");
                        break;
                    }

                    Food newFood = new Food(
                            0, name, calories, protein, carbs, fats
                    );

                    manager.addFood(newFood);
                    break;
                }

                case 2:
                    manager.displayFoods();
                    break;

                case 3: {
                    System.out.print("Enter Food ID: ");
                    int searchId = sc.nextInt();

                    Food foundFood = manager.searchFood(searchId);

                    if (foundFood != null) {
                        foundFood.displayFood();
                    } else {
                        System.out.println("Food Not Found!");
                    }
                    break;
                }

                case 4: {
                    System.out.print("Enter Food ID to delete: ");
                    int deleteId = sc.nextInt();

                    manager.deleteFood(deleteId);
                    break;
                }

                case 5: {
                    System.out.print("Enter Food ID: ");
                    int foodId = sc.nextInt();

                    Food food = manager.searchFood(foodId);

                    if (food != null) {
                        System.out.print("Enter quantity in grams: ");
                        double quantity = sc.nextDouble();

                        if (quantity <= 0) {
                            System.out.println("Quantity must be greater than zero!");
                            break;
                        }

                        calculator.displayNutrition(food, quantity);

                        DailyRecord record =
                                new DailyRecord(food, quantity);

                        record.saveRecord();

                    } else {
                        System.out.println("Food Not Found!");
                    }
                    break;
                }

                case 6: {
                    System.out.print("Enter daily calorie target: ");
                    double calories = sc.nextDouble();

                    System.out.print("Enter daily protein target: ");
                    double protein = sc.nextDouble();

                    System.out.print("Enter daily carbohydrates target: ");
                    double carbs = sc.nextDouble();

                    System.out.print("Enter daily fats target: ");
                    double fats = sc.nextDouble();

                    if (calories <= 0 || protein <= 0 ||
                            carbs <= 0 || fats <= 0) {
                        System.out.println("Targets must be greater than zero!");
                        break;
                    }

                    targetManager.setTargets(
                            calories, protein, carbs, fats
                    );
                    break;
                }

                case 7:
                    targetManager.displayTargets();
                    break;

                case 8:
                    targetManager.displayDailySummary();
                    break;

                case 9:
                    System.out.println(
                            "Thank you for using Food Nutrition Calculator!"
                    );
                    break;

                default:
                    System.out.println("Invalid Choice! Try Again.");
            }

        } while (choice != 9);

        sc.close();
    }
}
