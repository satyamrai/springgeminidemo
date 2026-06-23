package com.example.springgeminidemo.controller;

import com.example.springgeminidemo.service.ChatService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
public class ChatController {
    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @GetMapping
    public String ask(@RequestParam String question, @RequestHeader String username){
        return chatService.getDataFromModel(question,username);
    }
}
