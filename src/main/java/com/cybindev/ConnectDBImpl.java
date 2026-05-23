package com.cybindev;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.sql.DataSource;

public class ConnectDBImpl implements ConnectDB {

  private DataSourceConfig dsConfig;
  private DataSource ds;
  private PasswordUtilities passwordUtilities;

  private final static String SQL_QUERY_LOGIN = """
      SELECT *
      FROM users
      WHERE username = ?
      """;

  private final static String SQL_QUERY_REGISTER = """
      INSERT INTO users (username, password_hash, createdat)
      VALUES (?, ?, CURRENT_TIMESTAMP)
      """;

  public ConnectDBImpl(DataSourceConfig dsConfig) {
    this.dsConfig = dsConfig;
    this.ds = dsConfig.getDataSource();
    this.passwordUtilities = new PasswordUtilities();
  }

  @Override
  public boolean loginUser(String username, String password) throws SQLException {
    try (Connection con = this.ds.getConnection();
        PreparedStatement ps = con.prepareStatement(SQL_QUERY_LOGIN)) {

      ps.setString(1, username);

      try (ResultSet rs = ps.executeQuery()) {

        if (!rs.next())
          return false;

        String resultPWD = rs.getString("password_hash");

        if (!this.passwordUtilities.verifyPassword(password, resultPWD)) {
          return false;
        }

        return true;
      }
    }
  }

  @Override
  public boolean registerUser(String username, String password) throws SQLException {
    try (Connection con = this.ds.getConnection();
        PreparedStatement ps = con.prepareStatement(SQL_QUERY_REGISTER)) {

      // Implement registration logic here
      ps.setString(1, username);
      ps.setString(2, password);

      if (ps.executeUpdate() == 0)
        return false;

      return true;
    }
  }

}
