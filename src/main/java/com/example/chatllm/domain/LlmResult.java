package com.example.chatllm.domain;

public record LlmResult(
        String text,
        String provider,
        String model) {
}
