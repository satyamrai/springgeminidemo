package com.example.springgeminidemo.rag;

import jakarta.annotation.PostConstruct;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RagListDataLoader {
    public final VectorStore vectorStore;

    public RagListDataLoader(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    public void loadListDataToQdrant(){
        List<String> sampleData = getSampleData();
        List<Document> list = sampleData.stream()
                .map(Document::new)
                .toList();
        vectorStore.add(list);
    }
    private List<String> getSampleData() {
        return List.of("ARTIFICIAL INTELLIGENCE:\n" +
                "Artificial Intelligence is a field of computer science that focuses on creating systems capable of performing tasks that normally require human intelligence. These tasks include reasoning, learning, problem solving, natural language understanding, and decision making. Machine Learning and Deep Learning are major subsets of AI. AI is widely used in healthcare, finance, autonomous vehicles, and recommendation systems.\n",
                "SPRING BOOT:\n" +
                        "Spring Boot is a Java framework used to build production-ready applications quickly. It simplifies Spring application development by providing auto-configuration, embedded servers, starter dependencies, and production monitoring support. Developers commonly use Spring Boot for REST APIs, microservices, and enterprise applications. It integrates well with databases, messaging systems, and cloud platforms.\n",
                "SPACE EXPLORATION:\n" +
                        "Space exploration refers to the investigation of outer space using telescopes, satellites, space probes, and human spaceflight. Organizations like NASA, ISRO, ESA, and SpaceX actively contribute to space missions. Humans first landed on the Moon during the Apollo 11 mission in 1969. Modern missions focus on Mars exploration, reusable rockets, and deep-space research.\n",
        "HEALTH AND FITNESS:\n" +
                "Health and fitness involve maintaining physical and mental well-being through proper nutrition, exercise, sleep, and stress management",
                "CYBER SECURITY:\n" +
                        "Cyber security is the practice of protecting computer systems, networks, and data from cyber threats such as hacking, malware, ransomware, and phishing attacks. Organizations use firewalls, encryption, authentication mechanisms, and monitoring tools to secure digital assets. Zero Trust Architecture and Multi-Factor Authentication are commonly used modern security approaches.\n");
    }
}
