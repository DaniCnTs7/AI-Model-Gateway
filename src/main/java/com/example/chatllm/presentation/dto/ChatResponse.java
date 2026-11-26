package com.example.chatllm.presentation.dto;

public record ChatResponse(
        String answer,
        String provider,
        String model) {
}