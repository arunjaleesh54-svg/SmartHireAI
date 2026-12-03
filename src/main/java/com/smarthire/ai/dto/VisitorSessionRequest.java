package com.smarthire.ai.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class VisitorSessionRequest {
	
	
	@NotBlank(message="Email is required")
	@Email(message="please enter a valid email address")
	  
	
	private String email;
	
	VisitorSessionRequest(){
		 
		 
	 }
	
	
	
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
	 

}
