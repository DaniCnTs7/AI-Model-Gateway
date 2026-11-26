package com.example.chatllm.config;

import java.util.Map;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "ai")
public record AiProperties(
    String defaultModel,
    Map<String, ModelDefinition> models) {
  public record ModelDefinition(
      String provider,
      String model) {
  }

  public enum Provider {
    GOOGLE,
    OPENAI
  }
}
