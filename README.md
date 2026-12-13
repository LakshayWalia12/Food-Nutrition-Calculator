# 🍎 Food Nutrition Calculator

A Java and MySQL-based application designed to calculate, manage, and track daily food nutrition. The system helps users monitor their calorie intake and macronutrients, including protein, carbohydrates, and fats.

## 📌 Project Overview

The Food Nutrition Calculator allows users to manage food items, calculate nutritional values based on food quantity, save daily consumption records, and compare their nutritional intake with daily targets.

The application uses Java for its core functionality and MySQL for storing food details, nutrition records, and daily targets.

## ✨ Features

- **Add Food Items:** Add new food items with their nutritional information.
- **View All Foods:** Display all available food records.
- **Search Food:** Search for food items using their unique ID.
- **Delete Food:** Remove food records from the database.
- **Nutrition Calculation:** Calculate calories, protein, carbohydrates, and fats based on quantity in grams.
- **Save Daily Records:** Store daily food consumption details.
- **Set Nutrition Targets:** Set daily targets for calories and macronutrients.
- **View Daily Targets:** Display saved nutritional goals.
- **Daily Nutrition Summary:** Compare consumed nutrition with daily targets.
- **Remaining Nutrition:** Calculate the remaining nutritional allowance or show when a target has been exceeded.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Application development |
| MySQL | Database management |
| JDBC | Database connectivity |
| Maven | Dependency management |
| IntelliJ IDEA | Development environment |

## 📂 Project Structure

```text
FoodNutritionCalculator/
│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/nutrition/
│   │           ├── Main.java
│   │           ├── DBConnection.java
│   │           ├── Food.java
│   │           ├── FoodManager.java
│   │           ├── NutritionCalculator.java
│   │           ├── DailyRecord.java
│   │           └── TargetManager.java
│   │
│   └── test/
│
├── pom.xml
├── .gitignore
└── README.md
```

## 📖 Description of Java Classes

**1. Main.java**
- Provides the main application menu.
- Handles user input and connects different operations.

**2. DBConnection.java**
- Establishes a connection between Java and MySQL using JDBC.
- Reads the database password from an environment variable.

**3. Food.java**
- Represents food items and their nutritional information.
- Contains constructors, getters, setters, and display methods.

**4. FoodManager.java**
- Handles adding, displaying, searching, and deleting food records.

**5. NutritionCalculator.java**
- Calculates calories, protein, carbohydrates, and fats according to food quantity.

**6. DailyRecord.java**
- Stores daily food consumption records in the database.

**7. TargetManager.java**
- Manages daily nutrition targets.
- Displays daily nutrition summaries and compares consumed values with targets.

## 🗄️ Database Configuration

Database Name: `food_nutrition`

The application uses MySQL tables for:

- `food_items`
- `daily_records`
- `daily_targets`

The database must be configured before running the application. Create the required tables with columns matching the SQL queries in the Java source files.

## ⚙️ Requirements

- Java JDK 26 (as configured in the Maven project).
- MySQL Server.
- IntelliJ IDEA or another Java IDE.
- Maven support.
- MySQL Connector/J.

## 🚀 Installation and Setup

**Step 1: Clone the Repository**

```bash
git clone https://github.com/LakshayWalia12/Food-Nutrition-Calculator.git
```

**Step 2: Open the Project**

Open the cloned folder in IntelliJ IDEA and allow Maven to load the dependencies.

**Step 3: Configure MySQL**

- Start your MySQL server.
- Create a database named `food_nutrition`.
- Create the required tables according to the SQL queries used in the Java classes.

**Step 4: Configure Database Credentials**

Set the following Windows environment variable:

Variable Name:

`DB_PASSWORD`

Variable Value:

Your MySQL root password.

Do not store your actual database password in the source code or GitHub repository.

**Step 5: Run the Application**

Open:

`src/main/java/com/nutrition/Main.java`

Run the Main class to start the application.

## 🔄 Project Workflow

1. The user selects an operation from the main menu.
2. Food information is added or retrieved from MySQL.
3. Nutrition values are calculated according to the entered quantity.
4. Daily consumption records are saved.
5. Users can set and view daily nutrition targets.
6. The application generates a daily nutrition summary.

## 🔮 Future Enhancements

- Graphical User Interface (GUI).
- Weekly and monthly nutrition reports.
- Food category management.
- Export nutrition reports.
- Improved user experience.
- User login and personalized nutrition tracking.

## 👨‍💻 Project Information

**Project Name:** Food Nutrition Calculator

**Domain:** Java Application Development and Database Management

**Repository:** [Food Nutrition Calculator – GitHub](https://github.com/LakshayWalia12/Food-Nutrition-Calculator)

**Project Team:** Food Nutrition Calculator Team

