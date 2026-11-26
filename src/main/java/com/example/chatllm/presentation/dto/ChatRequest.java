package com.example.chatllm.presentation.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ChatRequest(

        @NotBlank @Size(max = 8000) String question,

        String model

) {
}