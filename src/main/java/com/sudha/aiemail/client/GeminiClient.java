package com.sudha.aiemail.client;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.util.UriComponentsBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import reactor.core.publisher.Mono;

@Service
public class GeminiClient {

    private static final Logger log = LoggerFactory.getLogger(GeminiClient.class);

    private final WebClient webClient;
    private final String apiKey;
    private final String modelName;

    public GeminiClient(
            @Value("${google.api.key}") String apiKey,
            @Value("${google.model.name:gemini-1.5-flash}") String modelName,
            WebClient.Builder builder) {

        this.apiKey = apiKey;
        this.modelName = modelName;
        this.webClient = builder.baseUrl("https://generativelanguage.googleapis.com").build();
    }

    public String generateContent(String prompt) {
        // Adjust payload to match the API docs for the model/method you call.
    	String requestBody = """
    	        {
    	          "contents": [
    	            {
    	              "parts": [
    	                { "text": "%s" }
    	              ]
    	            }
    	          ]
    	        }
    	        """.formatted(prompt);
        
        String finalURI = UriComponentsBuilder
                .fromPath("/v1/models/{model}:generateContent")
                .queryParam("key", apiKey)
                .buildAndExpand(modelName)
                .toUriString();
        log.info("Calling URI: {}", finalURI);
        log.info("Request Body: {}", requestBody);
        return webClient.post()
                // use a more likely endpoint pattern; change if docs show different method name
                .uri(finalURI)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(requestBody)
                .retrieve()
                .onStatus(status -> status.is4xxClientError() || status.is5xxServerError(),
                        response -> response.bodyToMono(String.class).flatMap(body -> {
                            String msg = String.format("API error %s: %s", response.statusCode(), body);
                            log.error(msg);
                            return Mono.error(new RuntimeException(msg));
                        }))
                .bodyToMono(String.class)
                .block();
    }
}
