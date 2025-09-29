package com.codingshuttle.youtube.hospitalManagement.error;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;

public class ApiError {
	private LocalDateTime timestamp;
	private String error;
	private HttpStatus statusCode;
	public ApiError(String error, HttpStatus statusCode) {
		super();
		this.timestamp = LocalDateTime.now();
		this.error = error;
		this.statusCode = statusCode;
	}
	
}
