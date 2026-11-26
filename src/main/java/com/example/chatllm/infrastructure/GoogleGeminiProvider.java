package com.example.chatllm.infrastructure;

import org.springframework.stereotype.Component;

import com.example.chatllm.exception.LlmProviderException;
import com.example.chatllm.domain.LlmPrompt;
import com.example.chatllm.domain.LlmProvider;
import com.example.chatllm.domain.LlmProviderType;
import com.example.chatllm.domain.LlmResult;
import com.google.genai.Client;
import com.google.genai.types.Content;
import com.google.genai.types.GenerateContentConfig;
import com.google.genai.types.GenerateContentResponse;
import com.google.genai.types.Part;

@Component
public class GoogleGeminiProvider implements LlmProvider {

  private final Client client;

  public GoogleGeminiProvider(Client client) {
    this.client = client;
  }

  @Override
  public LlmProviderType type() {
    return LlmProviderType.GOOGLE;
  }

  @Override
  public LlmResult generate(
      String model,
      LlmPrompt prompt) {

    try {

      Content systemInstruction = Content.fromParts(
          Part.fromText(prompt.systemPrompt()));

      GenerateContentConfig config = GenerateContentConfig.builder()
          .systemInstruction(systemInstruction)
          .build();

      GenerateContentResponse response = client.models.generateContent(
          model,
          prompt.userPrompt(),
          config);

      return new LlmResult(
          response.text(),
          type().name(),
          model);

    } catch (RuntimeException exception) {

      throw new LlmProviderException(
          "Error comunicando con Google Gemini",
          exception);
    }
  }
}
