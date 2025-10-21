package loginsignup;

/**
 * @author marilounanderson on 10/09/2025
 */

import java.nio.file.*;
import java.sql.*;

public class Database {
    private static Connection conn;

    public static void init() {
        try {
            Path dataDir = Paths.get("src", "main", "resources", "data");
            if (!Files.exists(dataDir)) Files.createDirectories(dataDir);
            String url = "jdbc:sqlite:" + dataDir.resolve("app.db").toAbsolutePath();

            conn = DriverManager.getConnection(url);
            try (Statement st = conn.createStatement()) {
                st.execute("""
                    CREATE TABLE IF NOT EXISTS users (
                      id INTEGER PRIMARY KEY AUTOINCREMENT,
                      username TEXT NOT NULL UNIQUE,
                      email TEXT NOT NULL UNIQUE,
                      password_hash TEXT NOT NULL,
                      created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
                    );
                """);
            }
        } catch (Exception e) {
            throw new RuntimeException("DB init failed", e);
        }
    }

    public static Connection get() throws SQLException {
        if (conn == null || conn.isClosed()) {
            throw new SQLException("DB not initialized or closed");
        }
        return conn;
    }
}
