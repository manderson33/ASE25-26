package loginsignup;

/**
 * @author marilounanderson on 10/09/2025
 */


import java.sql.*;

public class UserDao {

    public boolean usernameOrEmailExists(String username, String email) {
        String sql = "SELECT 1 FROM users WHERE username=? OR email=? LIMIT 1";
        try (PreparedStatement ps = Database.get().prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, email);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    public void create(String username, String email, String passwordHash) {
        String sql = "INSERT INTO users(username, email, password_hash) VALUES(?,?,?)";
        try (PreparedStatement ps = Database.get().prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, email);
            ps.setString(3, passwordHash);
            ps.executeUpdate();
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    public User findByUsernameOrEmail(String identity) {
        String sql = "SELECT id, username, email, password_hash FROM users WHERE username=? OR email=? LIMIT 1";
        try (PreparedStatement ps = Database.get().prepareStatement(sql)) {
            ps.setString(1, identity);
            ps.setString(2, identity);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new User(
                            rs.getInt("id"),
                            rs.getString("username"),
                            rs.getString("email"),
                            rs.getString("password_hash")
                    );
                }
                return null;
            }
        } catch (SQLException e) { throw new RuntimeException(e); }
    }
}
