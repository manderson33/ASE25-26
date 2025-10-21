package gradebookT;

import java.sql.*;

public class UserService {
    private static final String DB_URL = "jdbc:sqlite:/Users/marilounanderson/IdeaProjects/ASE25_26/src/main/resources/databases/studentInfo";

    public boolean addUser(String username, String password) {
        try (Connection conn = DriverManager.getConnection(DB_URL)) {
            String insertQuery = "INSERT INTO users(username, password) VALUES (?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(insertQuery);
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("DB Error: " + e.getMessage());
            return false;
        }
    }

    public boolean loginUser(String username, String password) {
        try (Connection conn = DriverManager.getConnection(DB_URL)) {
            String selectQuery = "SELECT * FROM users WHERE username = ? AND password = ?";
            PreparedStatement pstmt = conn.prepareStatement(selectQuery);
            pstmt.setString(1, username);
            pstmt.setString(2, password);

            ResultSet rs = pstmt.executeQuery();
            return rs.next(); // true if a row is found

        } catch (SQLException e) {
            System.out.println("DB Error: " + e.getMessage());
            return false;
        }
    }
}
