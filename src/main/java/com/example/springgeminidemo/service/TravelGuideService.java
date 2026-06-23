package com.example.springgeminidemo.service;

import com.example.springgeminidemo.advisors.TokenUsageAdvisor;
import com.example.springgeminidemo.dto.TripDetails;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.List;

@Service
public class TravelGuideService {
    private final ChatClient chatClient;

    @Value("classpath:/prompts/travel-template.st")
    private Resource travelGuide;

    public TravelGuideService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }
    ChatOptions chatOptions = ChatOptions.builder()
            .model("gemini-2.5-flash")
            .topK(3)
            .maxTokens(2000)
            .build();
    public String getTravelAdvice(String userQuery) {
        return chatClient.prompt()
                .advisors(List.of(new SimpleLoggerAdvisor(),
                        new TokenUsageAdvisor()))
                .system(travelGuide)
                .options(chatOptions)
                .user(userQuery)
                .call()
                .content();
    }
    public TripDetails getTripDetails(String userQuery) {
        return chatClient.prompt()
                .advisors(new TokenUsageAdvisor())
                .system(travelGuide)
                .options(chatOptions)
                .user(userQuery)
                .call()
                .entity(TripDetails.class);
    }

    public Flux<String> getStreamingTravelAdvice(String message){
        return chatClient.prompt()
                .advisors(new TokenUsageAdvisor())
                .user(message)
                .stream()
                .content();
    }

}
