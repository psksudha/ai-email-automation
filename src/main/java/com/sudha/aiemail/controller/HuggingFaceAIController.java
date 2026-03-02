package com.sudha.aiemail.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sudha.aiemail.client.HuggingFaceClient;

@RestController
@RequestMapping("/api/ai/huggingface")
public class HuggingFaceAIController {

    private final HuggingFaceClient huggingFaceClient;

    public HuggingFaceAIController(HuggingFaceClient huggingFaceClient) {
        this.huggingFaceClient = huggingFaceClient;
    }

    @GetMapping("/ask")
    public String ask(@RequestParam("prompt") String prompt) {
        return huggingFaceClient.generateText(prompt);
    }
}
