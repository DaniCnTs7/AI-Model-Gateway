package com.example.chatllm.config;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.boot.context.properties.ConfigurationProperties;

import com.example.chatllm.domain.LlmProviderType;

@ConfigurationProperties(prefix = "ai")
public record AiProperties(String defaultModel, Map<String, ModelDefinition> models) {
  public AiProperties {
    if (defaultModel == null || models.isEmpty()) {
      throw new IllegalArgumentException("Debe configurarse al menos un modelo");
    }

    models = Collections.unmodifiableMap(new LinkedHashMap<>(models));

    if (!models.containsKey(defaultModel)) {
      throw new IllegalArgumentException("El modelo predeterminado no existe: " + defaultModel);
    }

    models.forEach((alias, definition) -> {
      if (alias == null || alias.isBlank()) {
        throw new IllegalArgumentException("Existe un alias de modelo vacío");
      }

      if (definition == null) {
        throw new IllegalArgumentException("Configuración vacía para el modelo con alias: " + alias);
      }

    });
  }

  public record ModelDefinition(LlmProviderType provider, String model) {
    public ModelDefinition {
      if (provider == null) {
        throw new IllegalArgumentException("Debe configurarse un proveedor para el modelo");
      }

      if (model == null || model.isBlank()) {
        throw new IllegalArgumentException("Debe configurarse un nombre de modelo válido");
      }

      model = model.trim();
    }
  }
}
