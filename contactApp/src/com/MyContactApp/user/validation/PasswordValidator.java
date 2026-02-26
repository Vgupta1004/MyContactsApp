package com.MyContactApp.user.validation;

import com.MyContactApp.exception.ValidationException;

/**
 * Validates password strength requirements.
 */
public class PasswordValidator {
    public static void validate(String password) {
        if (password == null || password.length() < 8) {
            throw new ValidationException("Password must be at least 8 characters.");
        }
    }
}