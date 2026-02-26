package com.MyContactApp;

import com.MyContactApp.user.builder.UserBuilder;
import com.MyContactApp.user.model.User;
import com.MyContactApp.user.validation.PhoneValidator;
import com.MyContactApp.repository.UserRepository;
import com.MyContactApp.util.Validator;
import com.MyContactApp.exception.ValidationException;
import java.util.Scanner;

/**
 * MyContacts Application - UC1 Implementation
 * Handles real-time input validation and object construction.
 * @author Your Name
 * @version 1.0
 */
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UserRepository repo = UserRepository.getInstance(); 
        UserBuilder builder = new UserBuilder();

        System.out.println("=== User Registration (UC1) ===");

        // 1. Real-time First Name validation
        builder.firstName(readValidInput(sc, "First Name: ", Validator::validateName));

        // 2. Real-time Last Name validation
        builder.lastName(readValidInput(sc, "Last Name: ", Validator::validateName));

        // 3. Real-time Email validation (Format + Uniqueness)
        while (true) {
            String email = readValidInput(sc, "Email: ", Validator::validateEmail);
            if (repo.existsByEmail(email)) {
                System.out.println("Error: Email already taken.");
                continue;
            }
            builder.email(email);
            break;
        }

        System.out.print("Phone Number: ");
        // 4. Phone Number validation
        builder.phoneNumber(readValidInput(sc, "Phone Number (10 digits): ", PhoneValidator::validate));
        
        

        // 5. Real-time Password validation (Crucial to avoid NullPointerException)
        builder.password(readValidInput(sc, "Password (min 8 chars): ", Validator::validatePassword));

        // 6. User Type validation
        builder.type(readValidInput(sc, "User Type (FREE/PREMIUM): ", input -> {
            if (!input.equalsIgnoreCase("FREE") && !input.equalsIgnoreCase("PREMIUM")) {
                throw new ValidationException("Type must be FREE or PREMIUM.");
            }
        }));

        // Finalize: Now builder has all fields, build() won't crash!
        User user = builder.build();
        repo.save(user);
        System.out.println("\nRegistration Successful for " + user.getFirstName());
    }

    /**
     * Helper method to repeat input until it passes validation.
     */
    private static String readValidInput(Scanner sc, String prompt, java.util.function.Consumer<String> validator) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = sc.nextLine();
                validator.accept(input); // Throws ValidationException if invalid
                return input;
            } catch (ValidationException e) {
                System.out.println("Invalid: " + e.getMessage());
            }
        }
    }
}