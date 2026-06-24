package com.example.rag.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;
import org.springframework.ai.document.Document;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AgenticRagService {

    private final ChatClient chatClient;
    private final SearchService searchService;

    public AgenticRagService(ChatClient chatClient, SearchService searchService) {
        this.chatClient = chatClient;
        this.searchService = searchService;
    }

    public String ask(String question) {

        List<Document> docs =
                searchService.search(question);

        String context = docs.stream()
                .map(Document::getText)
                .collect(Collectors.joining("\n"));

        String prompt = """
                You are a helpful assistant.

                Context:
                %s

                Question:
                %s

                Answer only using context.
                """
                .formatted(context, question);

        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }
}