package com.wipro.ShipReservationSystrem.entity;


public class UserChangePassWord {
	
	
	
	private String userName;
	private String userOldPassword;
	private String userNewPassword;
	private String userConfirmPassword;
	public UserChangePassWord( String userName, String userOldPassword, String userNewPassword,String userConfirmPassword) {
		super();
		
		this.userName = userName;
		this.userOldPassword = userOldPassword;
		this.userNewPassword = userNewPassword;
		this.userConfirmPassword = userConfirmPassword;
	}
	
	public String getUserConfirmPassword() {
		return userConfirmPassword;
	}

	public void setUserConfirmPassword(String userConfirmPassword) {
		this.userConfirmPassword = userConfirmPassword;
	}

	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getUserOldPassword() {
		return userOldPassword;
	}
	public void setUserOldPassword(String userOldPassword) {
		this.userOldPassword = userOldPassword;
	}
	public String getUserNewPassword() {
		return userNewPassword;
	}
	public void setUserNewPassword(String userNewPassword) {
		this.userNewPassword = userNewPassword;
	}
	
	

}
