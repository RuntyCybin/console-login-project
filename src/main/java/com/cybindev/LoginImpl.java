package com.cybindev;

import java.sql.SQLException;

public class LoginImpl extends Login {

  public LoginImpl() {
    this.connectDB = new ConnectDBImpl(new DataSourceConfig());
    this.passwordUtilities = new PasswordUtilities();
  }

  @Override
  public String getName() {
    System.out.println("Insert your name here");
    name = scanner.nextLine();
    return name;
  }

  @Override
  public String getPassword() {
    System.out.println("Insert your password here");
    password = scanner.nextLine();
    return password;
  }

  @Override
  public boolean registerUser() throws SQLException {
    System.out.println("Registering user " + name);
    String hashedPwd = passwordUtilities.hashPassword(password);
    return connectDB.registerUser(name, hashedPwd);
  }

  @Override
  public boolean loginUser() throws SQLException {
    System.out.println("Logging in user " + name);
    return connectDB.loginUser(name, password);
  }

  public int showMenu() {
    System.out.println("Menu options:");
    System.out.println("1. Login");
    System.out.println("2. Register");
    System.out.println("3. Exit");
    System.out.print("Choose an option: ");
    return Integer.parseInt(scanner.nextLine());
  }

}
