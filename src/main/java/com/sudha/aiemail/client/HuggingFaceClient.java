package com.sudha.aiemail.client;

import java.util.Map;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class HuggingFaceClient {

    private final WebClient webClient;
    private final String modelName;

    public HuggingFaceClient( @Qualifier("huggingFaceAiClient") WebClient webClient, 
                             @Value("${huggingface.api.model}") String modelName) {
        this.webClient = webClient;
        this.modelName = modelName;
    }

    public String generateText(String prompt) {

        Map<String, String> request = Map.of("inputs", prompt);

        return webClient.post()
                .uri("/" + modelName)
                .bodyValue(request)
                .retrieve()
                .bodyToMono(String.class)
                .doOnNext(resp -> System.out.println("Response: " + resp))
                .block();
    }
}
