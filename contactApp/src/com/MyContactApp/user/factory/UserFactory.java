package com.MyContactApp.user.factory;

import com.MyContactApp.user.model.*;
import com.MyContactApp.exception.ValidationException;

/**
 * Factory Pattern implementation for UC1.
 */
public class UserFactory {
    public static User createUser(String type, String fName, String lName, String email, String phone, String pwd) {
        if ("PREMIUM".equalsIgnoreCase(type)) return new PremiumUser(fName, lName, email, phone, pwd);
        if ("FREE".equalsIgnoreCase(type)) return new FreeUser(fName, lName, email, phone, pwd);
        throw new ValidationException("Invalid User Type.");
    }
}