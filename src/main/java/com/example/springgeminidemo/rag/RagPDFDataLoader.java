package com.example.springgeminidemo.rag;

import jakarta.annotation.PostConstruct;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.ai.transformer.splitter.TextSplitter;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RagPDFDataLoader {

    private final VectorStore vectorStore;
    @Value("classpath:document/Satyam_Infotech_Enterprise_Handbook_RAG.pdf")
    private Resource pdfdoc;

    public RagPDFDataLoader(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }
    @PostConstruct
    public void loadPDF(){
        if (pdfdoc == null || !pdfdoc.exists()) {
            throw new RuntimeException("PDF document could not be found at the specified path!");
        }
        TikaDocumentReader documentReader = new TikaDocumentReader(pdfdoc);
        List<Document> documents = documentReader.get();
        TextSplitter textSplitter = TokenTextSplitter.builder().withChunkSize(100)
                .withMaxNumChunks(200).build();
        List<Document> splitDocs = textSplitter.split(documents);
        vectorStore.add(splitDocs);
    }
}
