package com.smarthire.ai.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class VisitorSession {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String email;
	private LocalDateTime createdAt;
	
	public VisitorSession() {
		
		
	}
	@Override
	public String toString() {
		return "VisitorSession [id=" + id + ", email=" + email + ", createdAt=" + createdAt + "]";
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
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
	
	public VisitorSession(Long id, String email, LocalDateTime createdAt) {
		super();
		this.id = id;
		this.email = email;
		this.createdAt = createdAt;
	}
	
	
	
	
	
	
	
	

}
