package com.MyContactApp.user.model;

import com.MyContactApp.util.PasswordHasher;

/**
 * Base Model for User Management (UC1).
 */
public abstract class User {
    private String firstName, lastName, email, phoneNumber, pwdHash;

    protected User(String firstName, String lastName, String email, String phoneNumber, String pwd) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.pwdHash = PasswordHasher.hash(pwd);
    }

    public String getFirstName() { return firstName; }
    public String getEmail() { return email; }
    public abstract String getUserType();
}