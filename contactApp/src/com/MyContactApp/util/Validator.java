package com.MyContactApp.util;

import java.util.regex.Pattern;
import com.MyContactApp.exception.*;

public class Validator {
	
	public static void validateName(String name) {
		if(name==null || name.trim().isEmpty()) {
			throw new ValidationException("Name Cannot be Empty");
		}
	}
	
	public static void validateEmail(String email) {
		String regex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
		if(email == null || !Pattern.matches(regex, email)) {
			throw new ValidationException("Invalid Email format.");
		}
	}
	
	public static void validatePassword(String password) {
		if(password == null || password.length() < 8) {
			throw new ValidationException("Password must be atleast 8 characters");
		}
	}
}
