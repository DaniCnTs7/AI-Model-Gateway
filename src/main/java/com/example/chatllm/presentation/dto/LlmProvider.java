package com.example.chatllm.presentation.dto;

import com.example.chatllm.config.AiProperties;

public interface LlmProvider {

  AiProperties.Provider provider();

  LlmResult generate(
      String model,
      LlmPrompt prompt);
}
