package org.example.authorisation;

import org.example.hashing.Encryption;
import org.example.storage.DatabaseHelp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

//Handles login & registration
public class UserAuth {

    // Register new user
    public void register(Scanner sc) {
        System.out.print("Enter username: ");
        String username = sc.nextLine();
        System.out.print("Enter master password: ");
        String password = sc.nextLine();

        String hash = Encryption.hashPassword(password);

        try (Connection conn = DatabaseHelp.getConnection();
             PreparedStatement stmt = conn.prepareStatement(
                     "INSERT INTO users(username, master_password_hash) VALUES(?, ?)")) {

            stmt.setString(1, username);
            stmt.setString(2, hash);
            stmt.executeUpdate();

            System.out.println("User registered successfully!");

        } catch (SQLException e) {
            System.out.println("Registration failed: " + e.getMessage());
        }
    }

    // Login existing user
    public int login(Scanner sc) {
        System.out.print("Enter username: ");
        String username = sc.nextLine();
        System.out.print("Enter master password: ");
        String password = sc.nextLine();

        String hash = Encryption.hashPassword(password);

        try (Connection conn = DatabaseHelp.getConnection();
             PreparedStatement stmt = conn.prepareStatement(
                     "SELECT id FROM users WHERE username = ? AND master_password_hash = ?")) {

            stmt.setString(1, username);
            stmt.setString(2, hash);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getInt("id");
            }

        } catch (SQLException e) {
            System.out.println("Login failed: " + e.getMessage());
        }
        return -1;
    }
}