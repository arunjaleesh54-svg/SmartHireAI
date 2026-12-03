package com.smarthire.ai.controller;

import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smarthire.ai.dto.VisitorSessionRequest;
import com.smarthire.ai.dto.VisitorSessionResponse;
import com.smarthire.ai.entity.VisitorSession;
import com.smarthire.ai.service.VisitorSessionService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/visitor-session")
public class VisitorSessionController {
	
	private final VisitorSessionService visitorSessionService;

	public VisitorSessionController(VisitorSessionService visitorSessionService) {
		
		this.visitorSessionService = visitorSessionService;
	} 
	
	@PostMapping
	public VisitorSessionResponse createVisitorSession(@Valid @RequestBody VisitorSessionRequest request,
			                                                           HttpSession session) {
		 VisitorSession savedSession= visitorSessionService.createVisitorSession(request.getEmail());
		 
		 session.setAttribute("visitorSessionId",savedSession.getId());
		 
		return new VisitorSessionResponse("visitor session created successfully",savedSession.getEmail(),
				                                                                  savedSession.getCreatedAt());
		
	}
@GetMapping("/csrf")
public CsrfToken getCsrfToken(CsrfToken csrfToken) {
	return csrfToken;
}

}
