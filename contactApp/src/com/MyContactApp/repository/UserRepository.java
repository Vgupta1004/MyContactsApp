package com.MyContactApp.repository;

import java.util.*;
import com.MyContactApp.user.model.*;

 /**
 * Repository for managing User persistence.
 * Implemented as a Singleton to maintain a single data store throughout the session.
 */

public class UserRepository {
    private static UserRepository instance;
    private Map<String, User> users = new HashMap<>();

    private UserRepository() {}

    public static UserRepository getInstance() {
        if (instance == null) { instance = new UserRepository(); }
        return instance;
    }

    public void save(User user) { users.put(user.getEmail(), user); }
    public boolean existsByEmail(String email) { return users.containsKey(email); }
}