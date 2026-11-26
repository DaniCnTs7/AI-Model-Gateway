package com.example.chatllm.domain;

public interface LlmProvider {

  LlmProviderType type();

  LlmResult generate(
      String model,
      LlmPrompt prompt);
}
