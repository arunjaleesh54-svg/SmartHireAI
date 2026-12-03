package com.smarthire.ai.controller;

import java.io.IOException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.smarthire.ai.dto.ResumeAnalysisResponseDto;
import com.smarthire.ai.entity.VisitorSession;
import com.smarthire.ai.repository.VisitorSessionRepository;
import com.smarthire.ai.service.ResumeService;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/api/resume")
public class ResumeController {

	
	private final ResumeService resumeService;
    private final VisitorSessionRepository visitorSessionRepository;
    
	public ResumeController(ResumeService resumeService,VisitorSessionRepository visitorSessionRepository) {
		this.resumeService = resumeService;
		this.visitorSessionRepository =visitorSessionRepository;
	}
	
	
@PostMapping("/upload")
public ResponseEntity<?>uploadResume(@RequestParam("file")MultipartFile file,@RequestParam("jobDescription")
                                                  String jobDescription,HttpSession session)throws IOException{
		
	Long visitorId=(Long)session.getAttribute("visitorSessionId");
	if(visitorId==null) {
		
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
				   .body("please register before uploading");
	}
	
	VisitorSession visitor=visitorSessionRepository.findById(visitorId)
            .orElseThrow(()->new RuntimeException("Visitor not found"));		
	
	ResumeAnalysisResponseDto analysisResult=resumeService.saveResume(visitor.getEmail(),file,jobDescription);
	
	return ResponseEntity.ok(analysisResult);
	}
	
	
	
	
}
