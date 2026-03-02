package com.sudha.aiemail.client;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sudha.aiemail.dto.AiStructuredResponse;
import lombok.RequiredArgsConstructor;
import reactor.util.retry.Retry;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.MediaType;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class OpenAiClient {
	
	@Qualifier("openAiWebClient")
    private final WebClient openAiWebClient;
    private final ObjectMapper objectMapper = new ObjectMapper();
    

    public OpenAiClient(@Qualifier("openAiWebClient") WebClient openAiWebClient) {
        this.openAiWebClient = openAiWebClient;
    }


    
    public AiStructuredResponse generateReply(String emailContent) {
        try {
            // Build request
            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("model", "gpt-3.5-turbo");
            requestBody.put("temperature", 0.7);

            List<Map<String, String>> messages = List.of(
                    Map.of("role", "system", "content", "You are a professional assistant generating email replies."),
                    Map.of("role", "user", "content", emailContent)
            );

            requestBody.put("messages", messages);

            // Call OpenAI API
            String responseBody = openAiWebClient.post()
                    .uri("/chat/completions")
                    .contentType(MediaType.APPLICATION_JSON)
                    .bodyValue(requestBody)
                    .retrieve()
                    .bodyToMono(String.class)
                    .retryWhen(Retry.backoff(3, Duration.ofSeconds(2))
                            .filter(throwable -> throwable instanceof WebClientResponseException.TooManyRequests))
                    .block();

            // Extract content
            String content = objectMapper.readTree(responseBody)
                    .path("choices").get(0)
                    .path("message")
                    .path("content")
                    .asText();

            return objectMapper.readValue(content, AiStructuredResponse.class);

        } catch (Exception e) {
            throw new RuntimeException("Failed to call OpenAI API", e);
        }
    }
}