package com.smarthire.ai.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

import com.fasterxml.jackson.databind.ObjectMapper;

@Configuration
public class OllamaConfig {

	
	
	  @Value("${ollama.api.url}")
	    private String ollamaUrl;

	    @Bean
	    public RestClient ollamaRestClient() {

	        return RestClient.builder()
	                .baseUrl(ollamaUrl)
	                .build();
	    }
	    @Bean
	    public ObjectMapper objectMapper() {
	    	return new ObjectMapper();
	    }
	}
	
	
	
	
	
	
	
	

