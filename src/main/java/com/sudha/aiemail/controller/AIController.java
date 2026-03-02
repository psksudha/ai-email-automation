package com.sudha.aiemail.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sudha.aiemail.client.GeminiClient;

@RestController
@RequestMapping("/api/ai")
public class AIController {

    private final GeminiClient geminiClient;

    public AIController(GeminiClient geminiClient) {
        this.geminiClient = geminiClient;
    }

   
    
    @GetMapping("/ask")
    public ResponseEntity<Map<String, String>> ask(@RequestParam("prompt") String prompt) {

        String result = geminiClient.generateContent(prompt);

        return ResponseEntity.ok(
            Map.of("response", result)
        );
    }
}
