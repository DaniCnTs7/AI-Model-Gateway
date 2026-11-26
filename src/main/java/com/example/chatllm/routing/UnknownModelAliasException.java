package com.example.chatllm.routing;

public class UnknownModelAliasException extends RuntimeException {

  public UnknownModelAliasException(String alias) {
    super("Modelo no configurado: " + alias);
  }

}
