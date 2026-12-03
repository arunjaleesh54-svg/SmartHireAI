package com.smarthire.ai.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.smarthire.ai.entity.VisitorSession;
import com.smarthire.ai.repository.VisitorSessionRepository;

@Service
public class VisitorSessionService {

	
	private final VisitorSessionRepository visitorSessionRepository;

	public VisitorSessionService(VisitorSessionRepository visitorSessionRepository) {
	
		this.visitorSessionRepository = visitorSessionRepository;
	}

	public VisitorSession createVisitorSession(String email) {
		 
		
		VisitorSession visitorSession=new VisitorSession ();
		
		
		visitorSession.setEmail(email);
		visitorSession.setCreatedAt(LocalDateTime.now()); 
		
		VisitorSession savedSession=visitorSessionRepository.save(visitorSession);
		
		return  savedSession;
		
		
		
	}
	
	
	
	
	
	
	
	
}
