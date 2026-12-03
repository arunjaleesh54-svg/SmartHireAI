package com.smarthire.ai.dto;

import java.util.List;

public class ResumeAnalysisResponseDto {
	
	
	private List<String> matchedSkills;
	private List<String> missingSkills;
	private double matchPercentage;
	private List<String> aiSuggestions;
	
	
	public List<String> getAiSuggestions() {
		return aiSuggestions;
	}
	public void setAiSuggestions(List<String> aiSuggestions) {
		this.aiSuggestions = aiSuggestions;
	}
	
	public List<String> getMatchedSkills() {
		return matchedSkills;
	}
	public void setMatchedSkills(List<String> matchedSkills) {
		this.matchedSkills = matchedSkills;
	}
	public List<String> getMissingSkills() {
		return missingSkills;
	}
	public void setMissingSkills(List<String> missingSkills) {
		this.missingSkills = missingSkills;
	}
	public double getMatchPercentage() {
		return matchPercentage;
	}
	public void setMatchPercentage(double matchPercentage) {
		this.matchPercentage = matchPercentage;
	}
	
	
	
	
	
	
	
	

}
