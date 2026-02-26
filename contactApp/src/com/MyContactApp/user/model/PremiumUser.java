package com.MyContactApp.user.model;

public class PremiumUser extends User{

	/**
	 * @param firstName
	 * @param lastName
	 * @param email
	 * @param phoneNumber
	 * @param pwd
	 */
	public PremiumUser(String firstName, String lastName, String email, String phoneNumber, String pwd) {
		super(firstName, lastName, email, phoneNumber, pwd);
	}
	
	@Override
	public String getUserType() {
		return "PREMIUM";
	}
	
}
