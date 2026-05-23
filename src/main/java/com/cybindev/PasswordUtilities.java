package com.cybindev;

import org.mindrot.jbcrypt.BCrypt;

public class PasswordUtilities {

  private static final int SALT_ROUNDS = 12;

  public String hashPassword(String plainPassword) {
    // Implement a proper hashing algorithm here (e.g., BCrypt, PBKDF2, etc.)
    return BCrypt.hashpw(plainPassword, BCrypt.gensalt(SALT_ROUNDS));
  }

  public boolean verifyPassword(String plainPassword, String hashedPassword) {
    // Implement proper password verification logic here
    return BCrypt.checkpw(plainPassword, hashedPassword);
  }
}
