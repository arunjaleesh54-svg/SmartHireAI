package com.smarthire.ai.service;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.smarthire.ai.dto.ResumeAnalysisResponseDto;

@Service
public class SkillMatchingService {

    private final OllamaService ollamaService;
    private final ObjectMapper objectMapper;

    public SkillMatchingService(OllamaService ollamaService,
                                ObjectMapper objectMapper) {
        this.ollamaService = ollamaService;
        this.objectMapper = objectMapper;
    }

    public ResumeAnalysisResponseDto analyzeSkills(
            String resumeText, String jobDescription) {

        String prompt = """
                        Analyze the resume against the job description.

        Identify the skills and responsibilities required by the job description.

        Compare them with the evidence available in the resume.

        Rules:
        1. Add a requirement to matchedSkills only when the resume
           explicitly demonstrates that skill or responsibility.
        2. Add unsupported requirements to missingSkills.
        3. Do not assume that related skills are equivalent.
        4. Do not invent experience or skills.
        5. Give practical suggestions to improve the resume
           based on the missing requirements.
        6. Every job requirement must appear in exactly one
   category: matchedSkills or missingSkills.

       7. Never include the same skill in both lists.

       8. Consider equivalent wording and practical evidence
   in the resume when identifying matches.

       9. A skill must not be marked missing if the resume
   clearly demonstrates that skill.

       10. Generate AI suggestions only for genuine skill gaps.

        Return ONLY valid JSON in this exact format:

        {
          "matchedSkills": ["Java"],
          "missingSkills": ["Test Case Design", "Bug Tracking"],
          "aiSuggestions": [
            "Add practical test case design experience.",
            "Mention bug tracking tools if you have used them."
          ]
        }

        Do not include explanations or markdown.

        RESUME:
        %s

        JOB DESCRIPTION:
        %s
        """.formatted(resumeText, jobDescription);
        try {
            String aiResponse =
                    ollamaService.generateResponse(prompt);

            int start = aiResponse.indexOf("{");
            int end = aiResponse.lastIndexOf("}");

            if (start == -1 || end == -1 || end < start) {
                throw new IllegalStateException(
                        "Invalid response received from AI");
            }

            String jsonResponse =
                    aiResponse.substring(start, end + 1);

            JsonNode root =
                    objectMapper.readTree(jsonResponse);

           List<String>matchedSkills=extractSkills(root,"matchedSkills");
           List<String>missingSkills=extractSkills(root,"missingSkills");
           List<String>aiSuggestions=extractSkills(root,"aiSuggestions");

            int totalSkills=matchedSkills.size()+missingSkills.size();
            
            double matchPercentage=totalSkills==0? 0.0:
            	(matchedSkills.size()*
            			
            			100.0)/totalSkills;
            	
            
            ResumeAnalysisResponseDto result=new ResumeAnalysisResponseDto();
           
            result.setMatchedSkills(matchedSkills);
            result.setMissingSkills(missingSkills);
            result.setMatchPercentage(Math.round(matchPercentage*100.0)/100.0);
            result.setAiSuggestions(aiSuggestions);
            return result;

        } catch (Exception e) {
            throw new RuntimeException(
                    "Skill matching failed: " + e.getMessage(), e);
        }
    }

    private List<String> extractSkills(
            JsonNode root, String fieldName) {

        List<String> skills = new ArrayList<>();

        JsonNode skillsNode = root.get(fieldName);

        if (skillsNode == null || !skillsNode.isArray()) {
            throw new IllegalStateException(
                    "Invalid skill data received from AI");
        }

        for (JsonNode skill : skillsNode) {
            if (skill.isTextual()
                    && !skill.asText().isBlank()) {
                skills.add(skill.asText().trim());
            }
        }

        return skills;
    }
}
