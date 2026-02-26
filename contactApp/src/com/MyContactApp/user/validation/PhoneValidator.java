package com.MyContactApp.user.validation;

import com.MyContactApp.exception.ValidationException;
import java.util.regex.Pattern;

/**
 * Validates phone number formats for UC1.
 */
public class PhoneValidator {
    private static final String REGEX = "^[0-9]{10}$";

    public static void validate(String phone) {
        if (phone == null || !Pattern.matches(REGEX, phone)) {
            throw new ValidationException("Phone number must be exactly 10 digits.");
        }
    }
}