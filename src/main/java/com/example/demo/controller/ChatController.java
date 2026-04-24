package com.example.demo.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.ChatRequest;
import com.example.demo.dto.ChatResponse;
import com.example.demo.entity.User;
import com.example.demo.service.ChatService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;

    @PostMapping("/{ticketId}")
    public ChatResponse chat(@PathVariable Long ticketId,
                             @RequestBody ChatRequest request) {

        // sementara dummy user (karena auth belum lu bikin)
        User user = new User();
        user.setId(1L);

        String reply = chatService.processChat(ticketId, request.getMessage());

        return new ChatResponse(reply);
    }
}