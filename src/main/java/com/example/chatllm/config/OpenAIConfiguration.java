package com.example.chatllm.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnExpression;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;

@Configuration
@ConditionalOnExpression("!'${ai.openai.api-key:}'.isBlank()")
public class OpenAIConfiguration {

  @Bean
  public OpenAIClient openAIClient(
      @Value("${ai.openai.api-key}") String apiKey) {

    return OpenAIOkHttpClient.builder()
        .apiKey(apiKey)
        .build();
  }
}
