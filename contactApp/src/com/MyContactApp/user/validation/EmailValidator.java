package com.MyContactApp.user.validation;

import com.MyContactApp.exception.ValidationException;
import java.util.regex.Pattern;

/**
 * Validates email format using Regular Expressions.
 */
public class EmailValidator {
    private static final String REGEX = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";

    public static void validate(String email) {
        if (email == null || !Pattern.matches(REGEX, email)) {
            throw new ValidationException("Invalid Email format.");
        }
    }
}