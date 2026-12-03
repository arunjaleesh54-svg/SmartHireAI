package com.smarthire.ai.service;

import java.io.IOException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.smarthire.ai.dto.ResumeAnalysisResponseDto;
import com.smarthire.ai.entity.Resume;
import com.smarthire.ai.repository.ResumeRepository;

@Service
public class ResumeService {
	
	       private final ResumeRepository resumeRepository;
	       private final  ResumeTextExtractionService  resumeTextExtractionService;
           private final SkillMatchingService skillMatchingService;
		   
		public ResumeService(ResumeRepository resumeRepository, 
				               ResumeTextExtractionService resumeTextExtractionService,
				                 SkillMatchingService skillMatchingService) {
		
			this.resumeRepository = resumeRepository;
			this.resumeTextExtractionService = resumeTextExtractionService;
			this.skillMatchingService = skillMatchingService;
		}

	public ResumeAnalysisResponseDto saveResume (String email,MultipartFile file,String jobDescription
			                            )throws IOException {
		validateResumeFile(file);
		validateJobDescription(jobDescription);
		
		Resume resume= new Resume();
		
		resume.setEmail(email);
		resume.setFilename(file.getOriginalFilename());
		resume.setFileData(file.getBytes());
		resume.setJobDescription(jobDescription.trim());
		
		
		
		String resumeText= resumeTextExtractionService.extractText(resume.getFileData(),
				                                                     resume.getFilename());
		System.out.println("Extravted resume text:");
		System.out.println(resumeText);
		
		ResumeAnalysisResponseDto analysisResult=skillMatchingService.analyzeSkills(resumeText, jobDescription);
		
		System.out.println("Skill Macthing Result");
		System.out.println(analysisResult);
		
		
		resumeRepository.save(resume);
		
		return analysisResult;
	}
	
	public void validateResumeFile(MultipartFile file) {

	    if (file == null || file.isEmpty()) {
	        throw new IllegalArgumentException("Please upload a resume");
	    }

	    if (file.getSize() > 5 * 1024 * 1024) {
	        throw new IllegalArgumentException("Resume size must not exceed 5 MB");
	    }

	    String fileName = file.getOriginalFilename();

	    if (fileName == null ||
	        !(fileName.toLowerCase().endsWith(".pdf") ||
	          fileName.toLowerCase().endsWith(".docx"))) {

	        throw new IllegalArgumentException("Only PDF and DOCX files are allowed");
	    }
	}
	    public void validateJobDescription(String jobDescription) {

	        if (jobDescription == null || jobDescription.isBlank()) {
	            throw new IllegalArgumentException("Please enter a job description");
	        }

	        jobDescription = jobDescription.trim();

	        if (jobDescription.length() < 30) {
	            throw new IllegalArgumentException("Job description must contain at least 30 characters");
	        }

	        if (jobDescription.length() > 10000) {
	            throw new IllegalArgumentException("Job description must not exceed 10000 characters");
	        }
	    }
	
	

	public void validateResumeDetails(String email,String jobDescription) {
		
		if(email==null || email.isBlank()) {
			throw new IllegalArgumentException ("Email is Requried");
			
		}
		
		if(jobDescription==null || jobDescription.isBlank()) {
			throw new IllegalArgumentException("job Description needed");
			
		}
		if(!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
			throw new IllegalArgumentException("Invalid email address");
			
		}
		
		
	}
}
