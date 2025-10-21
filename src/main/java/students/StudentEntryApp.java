package students;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

/**
 * @author marilounanderson on 23/09/2025
 */
public class StudentEntryApp {

    private static final String DB_URL = "jdbc:sqlite:/Users/marilounanderson/IdeaProjects/ASE25_26/src/main/resources/databases/studentInfo";

    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        try (Connection conn = DriverManager.getConnection(DB_URL)) {
            if(conn != null){
                System.out.print("Connected to database!");
                String insertQuery = "INSERT INTO students VALUES (?, ?, ?, ?)";
                //binds all the input into a single query
                PreparedStatement pstmt = conn.prepareStatement(insertQuery);

                System.out.println();
                System.out.print("Enter student ID: ");
                int id = input.nextInt();
                input.nextLine(); //consume the nextline

                System.out.print("Enter student name: ");
                String name = input.nextLine();

                System.out.print("Enter student grade level: ");
                int grade = input.nextInt();
                input.nextLine(); //consume the next line

                System.out.print("Enter student birthday (YYYY-MM-DD): ");
                String birthday = input.nextLine();

                //SQL follows a base 1 structure
                pstmt.setInt(1, id);
                pstmt.setString(2, name);
                pstmt.setInt(3, grade);
                pstmt.setString(4, birthday);
                pstmt.executeUpdate();

                System.out.println("Student successfully added!");
            }

        } catch (SQLException e) {
            System.out.println("SQLException or Error: " + e.getMessage());
        }
    }
}
