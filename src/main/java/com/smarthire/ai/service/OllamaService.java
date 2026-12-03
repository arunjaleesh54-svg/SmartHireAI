package com.smarthire.ai.service;

import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class OllamaService {
	
	 private final RestClient restClient;

	    @Value("${ollama.model}")
	    private String model;

	    public OllamaService(RestClient ollamaRestClient) {
	        this.restClient = ollamaRestClient;
	    }

	    public String generateResponse(String prompt) {

	        Map<String, Object> request = Map.of(
	                "model", model,
	                "prompt", prompt,
	                "stream", false,
	                "options", Map.of(
	                        "temperature", 0.2
	                )
	        );

	        Map<?, ?> response = restClient.post()
	                .uri("/api/generate")
	                .body(request)
	                .retrieve()
	                .body(Map.class);

	        if (response == null || response.get("response") == null) {
	            throw new IllegalStateException(
	                    "No response received from Ollama");
	        }

	        return response.get("response").toString();
	    }
	
	

}
