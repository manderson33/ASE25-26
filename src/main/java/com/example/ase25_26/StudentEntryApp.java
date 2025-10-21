package com.example.ase25_26;

/**
 * @author marilounanderson on 17/09/2025
 */
import java.sql.*;
import java.util.Scanner;

public class StudentEntryApp {

    private static final String DB_URL = "jdbc:sqlite:identifier.sqlite";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Connect to the database
        try (Connection conn = DriverManager.getConnection(DB_URL)) {
            if (conn != null) {
                System.out.println("✅ Connected to gradeBookDB.");

                // Prepare insert statement
                String insertSQL = "INSERT INTO Student (IDNumber, Name, GradeLevel, BirthDay) VALUES (?, ?, ?, ?)";
                PreparedStatement pstmt = conn.prepareStatement(insertSQL);

                System.out.print("Enter Student IDNumber (int): ");
                int id = scanner.nextInt();
                scanner.nextLine();  // consume newline

                System.out.print("Enter Student Name: ");
                String name = scanner.nextLine();

                System.out.print("Enter Grade Level (int): ");
                int grade = scanner.nextInt();
                scanner.nextLine(); // consume newline

                System.out.print("Enter Birthday (YYYY-MM-DD): ");
                String birthday = scanner.nextLine();  // DATE in SQLite is stored as TEXT in 'YYYY-MM-DD'

                // Bind values to SQL
                pstmt.setInt(1, id);
                pstmt.setString(2, name);
                pstmt.setInt(3, grade);
                pstmt.setString(4, birthday);

                // Execute
                pstmt.executeUpdate();
                System.out.println("🎉 Student record inserted successfully!");
            }
        } catch (SQLException e) {
            System.out.println("❌ Database error: " + e.getMessage());
        }
    }
}

