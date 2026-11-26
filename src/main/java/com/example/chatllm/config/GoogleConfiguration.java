package com.example.chatllm.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.google.genai.Client;

@Configuration
public class GoogleConfiguration {

  @Bean
  public Client googleGenAiClient(
      @Value("${ai.google.api-key}") String apiKey) {

    return Client.builder()
        .apiKey(apiKey)
        .build();
  }
}