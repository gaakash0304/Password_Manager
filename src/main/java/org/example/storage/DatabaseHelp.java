package org.example.storage;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseHelp {

    private static final String DB_URL = "jdbc:sqlite:password_store.db";

    // Get database connection
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }

    // Initialize database tables
    public static void initializeDatabase() {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {

            //users table
            String createUsersTable = "CREATE TABLE IF NOT EXISTS users ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "username TEXT UNIQUE NOT NULL, "
                    + "master_password_hash TEXT NOT NULL"
                    + ");";

            //passwords table
            String createPasswordsTable = "CREATE TABLE IF NOT EXISTS passwords ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "user_id INTEGER, "
                    + "site TEXT NOT NULL, "
                    + "username TEXT NOT NULL, "
                    + "password_encrypted TEXT NOT NULL, "
                    + "FOREIGN KEY(user_id) REFERENCES users(id)"
                    + ");";

            stmt.execute(createUsersTable);
            stmt.execute(createPasswordsTable);

            System.out.println("Database initialized successfully!");

        } catch (SQLException e) {
            System.out.println("Error initializing database: " + e.getMessage());
        }
    }
}
