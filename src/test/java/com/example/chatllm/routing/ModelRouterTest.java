package com.example.chatllm.routing;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.example.chatllm.config.AiProperties;
import com.example.chatllm.domain.LlmPrompt;
import com.example.chatllm.domain.LlmProvider;
import com.example.chatllm.domain.LlmProviderType;
import com.example.chatllm.domain.LlmResult;

public class ModelRouterTest {
  private ModelRouter router;
  private FakeProvider google;
  private FakeProvider openai;

  @BeforeEach
  void setUp() {
    AiProperties properties = new AiProperties(
        "gemini-fast",
        Map.of(
            "gemini-fast",
            new AiProperties.ModelDefinition(LlmProviderType.GOOGLE, "gemini-4-hydrogen"),
            "openai-main",
            new AiProperties.ModelDefinition(LlmProviderType.OPENAI, "gpt-6.2-astra")));

    google = new FakeProvider(LlmProviderType.GOOGLE);
    openai = new FakeProvider(LlmProviderType.OPENAI);

    router = new ModelRouter(
        properties,
        List.of(google, openai));
  }

  @Test
  void shouldUseDefaultModelWhenNoModelSpecified() {
    LlmPrompt prompt = new LlmPrompt("system", "question");
    LlmResult result = router.generate(null, prompt);

    assertEquals("gemini-4-hydrogen", google.lastModel);
    assertEquals("GOOGLE", result.provider());
    assertEquals(1, google.calls);
    assertEquals(0, openai.calls);
  }

  @Test
  void shouldUseOpenAiWhenAliasIsSpecified() {
    LlmPrompt prompt = new LlmPrompt("system", "question");
    LlmResult result = router.generate("openai-main", prompt);

    assertEquals("gpt-6.2-astra", openai.lastModel);
    assertEquals("OPENAI", result.provider());
    assertEquals(0, google.calls);
    assertEquals(1, openai.calls);
  }

  @Test
  void shouldUseDefaultModelWhenAliasIsBlank() {

    router.generate("   ",
        new LlmPrompt("system", "question"));

    assertEquals("gemini-4-hydrogen", google.lastModel);
  }

  @Test
  void shouldRejectUnknownModelAlias() {

    assertThrows(
        UnknownModelAliasException.class,
        () -> router.generate(
            "unknown-model",
            new LlmPrompt("system", "question")));

    assertEquals(0, google.calls);
    assertEquals(0, openai.calls);
  }

  @Test
  void shouldRejectUnregisteredProvider() {

    AiProperties properties = new AiProperties(
        "gemini-fast",
        Map.of(
            "gemini-fast",
            new AiProperties.ModelDefinition(
                LlmProviderType.GOOGLE,
                "gemini-4-hydrogen")));

    ModelRouter routerWithoutGoogle = new ModelRouter(
        properties,
        List.of(openai));

    assertThrows(
        ProviderNotRegisteredException.class,
        () -> routerWithoutGoogle.generate(
            null,
            new LlmPrompt("system", "question")));
  }

  @Test
  void shouldRejectDuplicateProviderImplementations() {

    FakeProvider secondGoogle = new FakeProvider(LlmProviderType.GOOGLE);

    AiProperties properties = new AiProperties(
        "gemini-fast",
        Map.of(
            "gemini-fast",
            new AiProperties.ModelDefinition(
                LlmProviderType.GOOGLE,
                "gemini-4-hydrogen")));

    assertThrows(
        IllegalStateException.class,
        () -> new ModelRouter(
            properties,
            List.of(google, secondGoogle)));
  }

  private static class FakeProvider implements LlmProvider {

    private final LlmProviderType type;

    private String lastModel;
    private int calls;

    FakeProvider(LlmProviderType type) {
      this.type = type;
    }

    @Override
    public LlmProviderType type() {
      return type;
    }

    @Override
    public LlmResult generate(
        String model,
        LlmPrompt prompt) {

      calls++;
      lastModel = model;

      return new LlmResult(
          "Respuesta simulada",
          type.name(),
          model);
    }
  }
}
