package com.example.chatllm.presentation.dto;

public record LlmResult(
    String text,
    String provider,
    String model) {
}
