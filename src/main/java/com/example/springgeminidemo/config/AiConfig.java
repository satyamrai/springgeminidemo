package com.example.springgeminidemo.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.rag.advisor.RetrievalAugmentationAdvisor;
import org.springframework.ai.rag.generation.augmentation.ContextualQueryAugmenter;
import org.springframework.ai.rag.preretrieval.query.transformation.TranslationQueryTransformer;
import org.springframework.ai.rag.retrieval.search.VectorStoreDocumentRetriever;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class AiConfig {
    @Bean
    public ChatClient chatClient(ChatModel chatModel,ChatMemory chatMemory,RetrievalAugmentationAdvisor retrievalAugmentationAdvisor){
        MessageChatMemoryAdvisor advisor =  MessageChatMemoryAdvisor.builder(chatMemory).build();
        return ChatClient.builder(chatModel).
               defaultAdvisors(List.of(advisor,retrievalAugmentationAdvisor))
        .build();
    }
    @Bean
    public RetrievalAugmentationAdvisor retrievalAugmentationAdvisor(VectorStore vectorStore,ChatModel chatModel){
        ChatClient.Builder translationBuilder = ChatClient.builder(chatModel);
        return RetrievalAugmentationAdvisor.builder()
                .queryTransformers(TranslationQueryTransformer.builder()
                        .chatClientBuilder(translationBuilder)
                        .targetLanguage("english")
                        .build())
                .documentRetriever(VectorStoreDocumentRetriever.builder()
                        .vectorStore(vectorStore)
                        .topK(2)
                        .similarityThreshold(0.7)
                        .build())
                .queryAugmenter(ContextualQueryAugmenter.builder()
                        .allowEmptyContext(false)
                        .build())
                .build();
    }
}
