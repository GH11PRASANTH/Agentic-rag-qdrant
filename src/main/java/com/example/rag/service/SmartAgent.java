package com.example.rag.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import org.springframework.ai.document.Document;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SmartAgent {

    private final SearchService searchService;
    private final ChatClient chatClient;

    public SmartAgent(SearchService searchService, ChatClient chatClient) {
        this.searchService = searchService;
        this.chatClient = chatClient;
    }

    public String execute(String query) {

        List<Document> docs =
                searchService.search(query);

        if(docs.isEmpty()) {

            return "No relevant data found.";
        }

        String context =
                docs.stream()
                        .map(Document::getText)
                        .collect(Collectors.joining("\n"));

        return chatClient.prompt()
                .user("""
                        Context:
                        %s

                        Question:
                        %s
                        """
                        .formatted(context, query))
                .call()
                .content();
    }
}