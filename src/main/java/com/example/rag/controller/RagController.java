package com.example.rag.controller;

import com.example.rag.service.SmartAgent;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/rag")
@Tag(name = "Agentic RAG", description = "Question Answering using Qdrant and OpenAI")
public class RagController {

    private final SmartAgent smartAgent;

    public RagController(SmartAgent smartAgent) {
        this.smartAgent = smartAgent;
    }

    @Operation(
            summary = "Ask Question",
            description = "Retrieve context from Qdrant and generate response using GPT"
    )
    @GetMapping("/{question}")
    public String ask(
            @RequestParam String question) {

        return smartAgent.execute(question);
    }
}