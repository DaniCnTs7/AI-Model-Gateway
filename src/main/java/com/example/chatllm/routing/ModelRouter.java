package com.example.chatllm.routing;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Component;

import com.example.chatllm.config.AiProperties;
import com.example.chatllm.domain.LlmPrompt;
import com.example.chatllm.domain.LlmProvider;
import com.example.chatllm.domain.LlmProviderType;
import com.example.chatllm.domain.LlmResult;

@Component
public class ModelRouter {
  private final AiProperties properties;

  private final Map<LlmProviderType, LlmProvider> providers;

  public ModelRouter(AiProperties properties, List<LlmProvider> providerList) {
    this.properties = properties;

    Map<LlmProviderType, LlmProvider> registry = new EnumMap<>(LlmProviderType.class);

    for (LlmProvider provider : providerList) {
      LlmProvider previous = registry.putIfAbsent(provider.type(), provider);

      if (previous != null) {
        throw new IllegalStateException(
            "Existe más de un proveedor para el tipo: " + provider.type());
      }
    }

    this.providers = Map.copyOf(registry);
  }

  public LlmResult generate(String requestedAlias, LlmPrompt prompt) {
    String alias = requestedAlias == null || requestedAlias.isBlank() ? properties.defaultModel() : requestedAlias;

    AiProperties.ModelDefinition definition = properties.models().get(alias);

    if (definition == null) {
      throw new UnknownModelAliasException("No se encontró un modelo con el alias: " + alias);
    }

    LlmProvider provider = providers.get(definition.provider());

    if (provider == null) {
      throw new ProviderNotRegisteredException(definition.provider());
    }

    return provider.generate(definition.model(), prompt);
  }
}
