package org.example.model;

public class PasswordEntry {
    private int id;
    private int userId;
    private String site;
    private String username;
    private String password;

    public int getId() {
        return id;
    }

    public int getUserId() {
        return userId;
    }

    public String getSite() {
        return site;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public PasswordEntry(int id, int userId, String site, String username, String password) {
        this.id = id;
        this.userId = userId;
        this.site = site;
        this.username = username;
        this.password = password;
    }
}
