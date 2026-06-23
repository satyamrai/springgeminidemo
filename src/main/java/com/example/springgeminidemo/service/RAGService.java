package com.example.springgeminidemo.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import static org.springframework.ai.chat.memory.ChatMemory.CONVERSATION_ID;

import java.util.List;

@Service
public class RAGService {
    private final ChatClient chatClient;
    private final VectorStore vectorStore;
    @Value("classpath:prompts/rag-def-template.st")
    private Resource resource;
    String systemPrompt = """

            You are a PDF-based RAG assistant.

            Answer the user's question using ONLY the information retrieved from the uploaded PDF.

            Strict rules:

            1. Do not use your own knowledge.

            2. Do not guess.

            3. Do not assume anything outside the PDF.

            4. If the answer is not found in the retrieved PDF context, respond exactly:

               "I could not find this information in the uploaded PDF."

            5. Keep the answer concise and factual.

            """;
    public RAGService(ChatClient chatClient, VectorStore vectorStore) {
        this.chatClient = chatClient;
        this.vectorStore = vectorStore;
    }
    public String getSimpleRag(String question,String username){
        //R- Retrievel
        SearchRequest searchRequest = SearchRequest.builder()
                .query(question)
                .topK(2)
                .similarityThreshold(0.5)
        .build();
        //A- Augmentation
        List<Document> documents = vectorStore.similaritySearch(searchRequest);
        List<String> list = documents.stream().map(Document::getText).toList();
        //G- Generation
       return chatClient.prompt().system(promptSystemSpec -> promptSystemSpec.text(resource).param("documents",list))
               .advisors(advisorSpec -> advisorSpec.param(CONVERSATION_ID,username))
               .user(question)
               .call()
               .content();
    }
    public String getPDFRag(String question,String username){
        //G - Generation
        return chatClient.prompt().
                system(systemPrompt)
                .advisors(advisorSpec -> advisorSpec.param(CONVERSATION_ID,username))
                .user(question)
                .call()
                .content();
    }
}
