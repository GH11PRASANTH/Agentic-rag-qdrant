package com.example.rag.service;

import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import org.springframework.ai.document.Document;
import java.util.List;

@Service
public class DocumentIngestionService {

    private final VectorStore vectorStore;

    public DocumentIngestionService(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    public void loadDocuments() {

        List<Document> docs = List.of(
                new Document("""
                        Spring Boot is a Java framework.
                        """),
                new Document("""
                        Qdrant is a Vector Database.
                        """),
                new Document("""
                        Semantic Search uses embeddings.
                        """)
        );

        vectorStore.add(docs);
    }
}