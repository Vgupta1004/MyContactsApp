package com.MyContactApp.user.model;

public class FreeUser extends User{

	/**
	 * @param firstName
	 * @param lastName
	 * @param email
	 * @param phoneNumber
	 * @param pwd
	 */
	public FreeUser(String firstName, String lastName, String email, String phoneNumber, String pwd) {
		super(firstName, lastName, email, phoneNumber, pwd);
	}
	
	@Override
	public String getUserType() {
		return "FREE";
	}
	
	
}
