package com.cybindev;

import java.sql.SQLException;
import java.util.Scanner;

public abstract class Login {

  public String name;
  public String password;

  public abstract String getName();

  public abstract String getPassword();

  public ConnectDB connectDB;
  public PasswordUtilities passwordUtilities;

  protected final Scanner scanner = new Scanner(System.in);

  public boolean registerUser() throws SQLException {
    return true;
  }

  public boolean loginUser() throws SQLException {
    return true;
  }

  public void closeScanner() {
    this.scanner.close();
  }

  protected abstract int showMenu();

}
