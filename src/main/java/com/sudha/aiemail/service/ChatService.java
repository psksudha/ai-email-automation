package com.sudha.aiemail.service;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class ChatService {
	private static final Logger log = LoggerFactory.getLogger(ChatService.class);
    private final ChatClient chatClient;

    public ChatService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public String ask(String message) {
    	 log.info("Sending request to Ollama with message: {}", message);

         try {
             String response = chatClient.prompt()
                     .user(message)
                     .call()
                     .content();

             log.info("Received response from Ollama"+ response);
             return response;

         } catch (Exception ex) {
             log.error("Error while calling Ollama", ex);
             throw new RuntimeException("AI service is currently unavailable");
         }
    }
}
