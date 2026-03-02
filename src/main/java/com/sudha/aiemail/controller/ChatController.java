package com.sudha.aiemail.controller;


import org.springframework.web.bind.annotation.*;

import com.sudha.aiemail.dto.ChatRequest;
import com.sudha.aiemail.dto.ChatResponse;
import com.sudha.aiemail.service.ChatService;

@RestController
@RequestMapping("/chat")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping
    public ChatResponse chat(@RequestBody ChatRequest request) {

        String result = chatService.ask(request.getMessage());

        return new ChatResponse(result);
    }
}