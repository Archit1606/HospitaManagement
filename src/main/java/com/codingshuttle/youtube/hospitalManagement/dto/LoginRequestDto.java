package com.codingshuttle.youtube.hospitalManagement.dto;

import lombok.Data;

@Data
public class LoginRequestDto {
	private String username;
	private String password;
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public LoginRequestDto(String username, String password) {
		super();
		this.username = username;
		this.password = password;
	}
	@Override
	public String toString() {
		return "LoginRequestDto [username=" + username + ", password=" + password + "]";
	}
	
}
