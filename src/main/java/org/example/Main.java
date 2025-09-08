package org.example;

import org.example.storage.DatabaseHelp;

public class Main {
    public static void main(String[] args) {

        System.out.println("Start password manager");
        DatabaseHelp.initializeDatabase();
    }
}