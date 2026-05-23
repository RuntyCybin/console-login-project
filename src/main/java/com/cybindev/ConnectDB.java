package com.cybindev;

import java.sql.SQLException;

public interface ConnectDB {
  boolean loginUser(String username, String password) throws SQLException;

  boolean registerUser(String username, String password) throws SQLException;

}