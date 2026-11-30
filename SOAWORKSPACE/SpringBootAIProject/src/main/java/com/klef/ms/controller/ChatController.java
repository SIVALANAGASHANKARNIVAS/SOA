package com.klef.ms.controller;

import com.klef.ms.dto.ChatRequest;
import com.klef.ms.dto.ChatResponse;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatClient chatClient;

    public ChatController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @PostMapping
    public ResponseEntity<ChatResponse> chat(
            @RequestBody ChatRequest request) {

        if (request.message() == null ||
                request.message().isBlank()) {
            return ResponseEntity.badRequest()
                    .body(new ChatResponse(
                            "Please enter a question."));
        }

        String answer = chatClient.prompt()
                .user(request.message())
                .call()
                .content();

        return ResponseEntity.ok(
                new ChatResponse(answer));
    }
}