package com.example.chatllm.domain;

public interface LlmGateway {
  String generate(String prompt);
}
