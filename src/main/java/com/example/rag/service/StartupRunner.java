package com.example.rag.service;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupRunner implements CommandLineRunner {

    private final DocumentIngestionService service;

    public StartupRunner(DocumentIngestionService service) {
        this.service = service;
    }

    @Override
    public void run(String... args) {

        service.loadDocuments();

        System.out.println("Documents Loaded");
    }
}