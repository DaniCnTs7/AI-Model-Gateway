package com.example.chatllm.routing;

import com.example.chatllm.domain.LlmProviderType;

public class ProviderNotRegisteredException extends RuntimeException {

  public ProviderNotRegisteredException(LlmProviderType provider) {
    super("Proveedor no registrado: " + provider);
  }

}
