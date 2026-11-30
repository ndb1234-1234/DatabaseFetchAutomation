
package com.dhana;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DatabaseFetch {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/task2_database";
        String username = "root";
        String password = System.getenv("DB_PASSWORD");

        if (password == null || password.isBlank()) {
            System.out.println("Please configure the DB_PASSWORD environment variable.");
            return;
        }

        String query = "SELECT * FROM students";

        try {
            // Establish database connection
            Connection connection =
                    DriverManager.getConnection(url, username, password);

            System.out.println("Database connected successfully!");
            System.out.println("--------------------------------");

            // Execute SQL query
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query);

            // Display retrieved student details
            System.out.println("Student Details");
            System.out.println("--------------------------------");

            while (resultSet.next()) {

                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                String email = resultSet.getString("email");
                String course = resultSet.getString("course");

                System.out.println("ID: " + id);
                System.out.println("Name: " + name);
                System.out.println("Email: " + email);
                System.out.println("Course: " + course);
                System.out.println("--------------------------------");
            }

            resultSet.close();
            statement.close();
            connection.close();

            System.out.println("Data fetched successfully!");

        } catch (Exception e) {
            System.out.println("Database connection failed!");
            e.printStackTrace();
        }
    }
}
