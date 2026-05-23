package com.cybindev;

import java.sql.SQLException;

public class Main {

    public Main() {

    }

    public static void main(String[] args) throws SQLException {
        final Login login = new LoginImpl();
        int option = 0;
        String name = "";
        String password = "";

        do {
            switch (option) {
                case 1:
                    System.out.println("Logging in user...");
                    name = login.getName();
                    password = login.getPassword();
                    if (login.loginUser()) {
                        System.out.println("Login successful!");
                    } else {
                        System.out.println("Login failed!");
                    }
                    break;
                case 2:
                    System.out.println("Registering user...");
                    name = login.getName();
                    password = login.getPassword();
                    System.out.println("Hello " + name);
                    System.out.println("Your password is " + password);
                    login.registerUser();
                    break;
                default:
                    break;
            }
            option = login.showMenu();
        } while (option != 3);

        login.closeScanner();
    }
}