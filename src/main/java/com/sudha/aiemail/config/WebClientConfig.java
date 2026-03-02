package com.sudha.aiemail.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Value("${ai.api.key}")
    private String apiKey;
    
    @Value("${huggingface.api.token}")
    private String huggingfaceApiToken;
    
    @Bean
    public WebClient.Builder webClientBuilder() {
        return WebClient.builder();
    }

    @Bean
    public WebClient openAiWebClient() {
        return WebClient.builder()
                .baseUrl("https://api.openai.com/v1")
                .defaultHeader(HttpHeaders.AUTHORIZATION, "Bearer " + apiKey)
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .build();
    }
    
    
	@Bean
	public WebClient huggingFaceAiClient(WebClient.Builder builder) {
	    return WebClient.builder()
	            .baseUrl("https://api-inference.huggingface.co/models")
	            .defaultHeader(HttpHeaders.AUTHORIZATION, "Bearer " + huggingfaceApiToken)
	            .build();
	}
}