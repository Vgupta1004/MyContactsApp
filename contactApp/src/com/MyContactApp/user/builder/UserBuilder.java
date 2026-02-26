package com.MyContactApp.user.builder;

import com.MyContactApp.user.model.User;
import com.MyContactApp.user.factory.UserFactory;

/**
 * Builder Pattern implementation for UC1.
 */
public class UserBuilder {
    private String firstName, lastName, email, phoneNumber, password, type;

    public UserBuilder firstName(String fn) { this.firstName = fn; return this; }
    public UserBuilder lastName(String ln) { this.lastName = ln; return this; }
    public UserBuilder email(String e) { this.email = e; return this; }
    public UserBuilder phoneNumber(String p) { this.phoneNumber = p; return this; }
    public UserBuilder password(String pw) { this.password = pw; return this; }
    public UserBuilder type(String t) { this.type = t; return this; }

    public User build() {
        return UserFactory.createUser(type, firstName, lastName, email, phoneNumber, password);
    }
}