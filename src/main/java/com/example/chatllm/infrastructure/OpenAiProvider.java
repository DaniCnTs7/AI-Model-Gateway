package com.example.chatllm.infrastructure;

import java.util.stream.Collectors;

import org.springframework.boot.autoconfigure.condition.ConditionalOnExpression;
import org.springframework.stereotype.Component;

import com.example.chatllm.domain.LlmPrompt;
import com.example.chatllm.domain.LlmProvider;
import com.example.chatllm.domain.LlmProviderType;
import com.example.chatllm.domain.LlmResult;
import com.openai.client.OpenAIClient;
import com.openai.models.responses.ResponseCreateParams;

@Component
@ConditionalOnExpression("!'${ai.openai.api-key:}'.isBlank()")
public class OpenAiProvider implements LlmProvider {

  private final OpenAIClient client;

  public OpenAiProvider(OpenAIClient client) {
    this.client = client;
  }

  @Override
  public LlmProviderType type() {
    return LlmProviderType.OPENAI;
  }

  @Override
  public LlmResult generate(
      String model,
      LlmPrompt prompt) {

    var params = ResponseCreateParams.builder()
        .model(model)
        .instructions(prompt.systemPrompt())
        .input(prompt.userPrompt())
        .build();

    var response = client.responses().create(params);

    String text = response.output().stream()
        .flatMap(item -> item.message().stream())
        .flatMap(msg -> msg.content().stream())
        .flatMap(content -> content.outputText().stream())
        .map(outputText -> outputText.text())
        .collect(Collectors.joining());

    return new LlmResult(
        text,
        type().name(),
        model);
  }
}