package com.example.chatllm.application;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.chatllm.config.AiProperties;
import com.example.chatllm.presentation.dto.LlmPrompt;
import com.example.chatllm.presentation.dto.LlmProvider;
import com.example.chatllm.presentation.dto.LlmResult;

@Service
public class ChatApplicationService {

    private final AiProperties properties;

    private final Map<AiProperties.Provider, LlmProvider> providerRegistry;

    public ChatApplicationService(
            AiProperties properties,
            List<LlmProvider> providers) {

        this.properties = properties;

        this.providerRegistry = providers.stream()
                .collect(Collectors.toUnmodifiableMap(
                        provider -> provider.provider(),
                        Function.identity()));
    }

    public LlmResult ask(
            String modelAlias,
            String question) {

        // 1. Seleccionar modelo por defecto
        String selectedModel = (modelAlias == null || modelAlias.isBlank())
                ? properties.defaultModel()
                : modelAlias;

        // 2. Buscar configuración
        var modelDefinition = properties.models().get(selectedModel);

        if (modelDefinition == null) {
            throw new IllegalArgumentException(
                    "Modelo no configurado: " + selectedModel);
        }

        // 3. Resolver proveedor
        LlmProvider provider = providerRegistry.get(
                AiProperties.Provider.valueOf(modelDefinition.provider()));

        if (provider == null) {
            throw new IllegalStateException(
                    "Proveedor no disponible");
        }

        // 4. Ejecutar modelo
        return provider.generate(
                modelDefinition.model(),
                new LlmPrompt(
                        "Eres un asistente experto en ingeniería de software.",
                        question));
    }
}
