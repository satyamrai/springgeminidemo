package com.example.springgeminidemo.controller;

import com.example.springgeminidemo.service.RAGService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/rag")
public class RagController {
    private final RAGService ragService;

    public RagController(RAGService ragService) {
        this.ragService = ragService;
    }

    @GetMapping("simple-rag")
    public String ragForSampleList(@RequestParam String question, @RequestHeader String username){
        return ragService.getSimpleRag(question,username);
    }
    @GetMapping("pdf-rag")
    public String ragForPDFData(@RequestParam String question, @RequestHeader String username){
        return ragService.getPDFRag(question,username);
    }
}
