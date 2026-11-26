package com.example.chatllm.domain;

public record LlmPrompt(
        String systemPrompt,
        String userPrompt) {
}
