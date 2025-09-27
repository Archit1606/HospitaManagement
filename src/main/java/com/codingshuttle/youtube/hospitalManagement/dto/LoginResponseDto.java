package com.codingshuttle.youtube.hospitalManagement.dto;

import lombok.Data;

@Data
public class LoginResponseDto {
	String jwt;
	Long userId;
	public LoginResponseDto(String jwt, Long userId) {
		super();
		this.jwt = jwt;
		this.userId = userId;
	}
	public String getJwt() {
		return jwt;
	}
	public void setJwt(String jwt) {
		this.jwt = jwt;
	}
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	
}
