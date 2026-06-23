package com.example.springgeminidemo.advisors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClientRequest;
import org.springframework.ai.chat.client.ChatClientResponse;
import org.springframework.ai.chat.client.advisor.api.CallAdvisor;
import org.springframework.ai.chat.client.advisor.api.CallAdvisorChain;
import org.springframework.ai.chat.metadata.Usage;
import org.springframework.ai.chat.model.ChatResponse;


public class TokenUsageAdvisor implements CallAdvisor {
    Logger logger = LoggerFactory.getLogger(TokenUsageAdvisor.class);
    @Override
    public ChatClientResponse adviseCall(ChatClientRequest chatClientRequest, CallAdvisorChain callAdvisorChain) {
        ChatClientResponse chatClientResponse = callAdvisorChain.nextCall(chatClientRequest);
        ChatResponse chatResponse = chatClientResponse.chatResponse();
        Usage usage = chatResponse.getMetadata().getUsage();
        if(usage!=null){
            Integer inputToken = usage.getPromptTokens();
            Integer outputToken = usage.getCompletionTokens();
            Integer totalToken = usage.getTotalTokens();
            logger.info("input token {} output token {} total token {}",inputToken,outputToken,totalToken);
        }
        return chatClientResponse;
    }

    @Override
    public String getName() {
        return "TokenUsageAdvisor";
    }

    @Override
    public int getOrder() {
        return 2;
    }
}
