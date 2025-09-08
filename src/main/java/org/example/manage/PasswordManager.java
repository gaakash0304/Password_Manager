package org.example.manage;

import org.example.model.PasswordEntry;
import org.example.storage.DatabaseHelp;
import org.example.hashing.Encryption;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PasswordManager {

    private final int userId;

    public PasswordManager(int userId) {
        this.userId = userId;
    }

    // Add a new password
    public void addPassword(Scanner sc) {
        System.out.print("Enter site: ");
        String site = sc.nextLine();
        System.out.print("Enter username: ");
        String username = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();

        String encrypted = Encryption.encrypt(password);

        try (Connection conn = DatabaseHelp.getConnection();
             PreparedStatement stmt = conn.prepareStatement(
                     "INSERT INTO passwords(user_id, site, username, password_encrypted) VALUES(?, ?, ?, ?)")) {

            stmt.setInt(1, userId);
            stmt.setString(2, site);
            stmt.setString(3, username);
            stmt.setString(4, encrypted);
            stmt.executeUpdate();

            System.out.println("Password saved!");

        } catch (SQLException e) {
            System.out.println("Failed to save password: " + e.getMessage());
        }
    }

    // View saved passwords
    public void viewPasswords() {
        List<PasswordEntry> list = new ArrayList<>();
        try (Connection conn = DatabaseHelp.getConnection();
             PreparedStatement stmt = conn.prepareStatement(
                     "SELECT * FROM passwords WHERE user_id = ?")) {

            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("id");
                String site = rs.getString("site");
                String uname = rs.getString("username");
                String pass = Encryption.decrypt(rs.getString("password_encrypted"));

                list.add(new PasswordEntry(id, userId, site, uname, pass));
            }

            if (list.isEmpty()) {
                System.out.println("⚠ No passwords stored.");
            } else {
                list.forEach(System.out::println);
            }

        } catch (SQLException e) {
            System.out.println("Failed to fetch passwords: " + e.getMessage());
        }
    }

    // Delete password
    public void deletePassword(Scanner sc) {
        System.out.print("Enter password ID to delete: ");
        int id = sc.nextInt();

        try (Connection conn = DatabaseHelp.getConnection();
             PreparedStatement stmt = conn.prepareStatement(
                     "DELETE FROM passwords WHERE id = ? AND user_id = ?")) {

            stmt.setInt(1, id);
            stmt.setInt(2, userId);

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Password deleted!");
            } else {
                System.out.println("No matching record found.");
            }

        } catch (SQLException e) {
            System.out.println("Deletion failed: " + e.getMessage());
        }
    }
}
