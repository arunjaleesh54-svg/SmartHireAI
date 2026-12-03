package com.smarthire.ai.dto;

import java.time.LocalDateTime;

public class VisitorSessionResponse {
	
	private String message;
	private String email;
	private LocalDateTime createdAt;
	
	public  VisitorSessionResponse() {
		
	}
	
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	
	public VisitorSessionResponse(String message, String email, LocalDateTime createdAt) {
		super();
		this.message = message;
		this.email = email;
		this.createdAt = createdAt;
	}
	
	
	
	
	
	

}
