package com.example.springgeminidemo.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import static org.springframework.ai.chat.memory.ChatMemory.CONVERSATION_ID;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    private final ChatClient chatClient;

    public ChatService(ChatClient chatClient, ChatMemory chatMemory) {
        this.chatClient = chatClient;
    }
    public  String getDataFromModel(String question,String username){
        return chatClient.prompt()
                .user(question)
                .advisors(adviceSpec-> adviceSpec.param(CONVERSATION_ID,username) )
                .call()
                .content();
    }
}
