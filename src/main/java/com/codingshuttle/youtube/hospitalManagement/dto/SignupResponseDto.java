package com.codingshuttle.youtube.hospitalManagement.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor


public class SignupResponseDto {
	private Long id;
	private String username;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	@Override
	public String toString() {
		return "SignupResponseDto [id=" + id + ", username=" + username + "]";
	}
	public SignupResponseDto(Long id, String username) {
		super();
		this.id = id;
		this.username = username;
	}
	
}
