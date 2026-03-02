package com.sudha.aiemail.service;

import com.sudha.aiemail.client.OpenAiClient;
import com.sudha.aiemail.dto.AiStructuredResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final OpenAiClient openAiClient;

    public AiStructuredResponse generateEmailReply(String emailContent) {
        return openAiClient.generateReply(emailContent);
    }
}