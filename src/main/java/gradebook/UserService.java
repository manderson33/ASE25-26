package gradebook;

import javafx.scene.control.Alert;

import java.sql.*;

/**
 * @author marilounanderson on 01/10/2025
 */
public class UserService {
    private static final String DB_URL = "jdbc:sqlite:/Users/marilounanderson/IdeaProjects/ASE25_26/src/main/resources/databases/studentInfo";

    public boolean addUser(String username, String password) {
        try(Connection conn = DriverManager.getConnection(DB_URL)){
            String query = "INSERT INTO users(username, password) VALUES (?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            pstmt.executeUpdate();
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("Signup Successful!!");
            return true;

        } catch (SQLException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Signup failed!");
            return false;
        }
    }
    public boolean loginUser(String username, String password) {
        try(Connection conn = DriverManager.getConnection(DB_URL)) {
            String query = "SELECT * FROM users WHERE username = ? AND password = ?";
            PreparedStatement pstmt = conn.prepareStatement(query);
            ResultSet rs = pstmt.executeQuery();
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("Login Successful!");
            return rs.next(); // true if row exist in the database

        } catch (SQLException e) {

            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Login failed!");
            return false;
        }
    }
}
