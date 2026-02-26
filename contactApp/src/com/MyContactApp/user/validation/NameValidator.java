package com.MyContactApp.user.validation;

import com.MyContactApp.exception.ValidationException;

/**
 * Validates that names are not null or empty.
 */
public class NameValidator {
    public static void validate(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new ValidationException("Name cannot be empty.");
        }
    }
}