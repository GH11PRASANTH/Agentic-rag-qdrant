package com.example.rag.tools;

import org.springframework.stereotype.Component;

@Component
public class SearchTool implements AgentTool {

    @Override
    public String execute(String input) {

        return "Searching Qdrant...";
    }
}