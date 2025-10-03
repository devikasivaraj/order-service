package com.devika.order.dto;

public class UserDto {

	private int userId;
	private String userName;
	private String address;
	private String userPassword;
	private String city;

	public UserDto(int userId, String userName, String address, String userPassword, String city) {
		super();
		this.userId = userId;
		this.userName = userName;
		this.address = address;
		this.userPassword = userPassword;
		this.city = city;
	}

	public UserDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getUserPassword() {
		return userPassword;
	}

	public void setUserPassword(String userPassword) {
		this.userPassword = userPassword;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

}
