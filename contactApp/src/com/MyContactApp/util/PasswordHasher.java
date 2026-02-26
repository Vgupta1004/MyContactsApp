package com.MyContactApp.util;

import java.security.*;

/**
 * Utility for securing user credentials.
 * Uses SHA-256 algorithm to hash passwords.
 */
public class PasswordHasher {
    public static String hash(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hashed = md.digest(password.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : hashed) { sb.append(String.format("%02x", b)); }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Critical Error: Hashing algorithm not found.");
        }
    }
}
