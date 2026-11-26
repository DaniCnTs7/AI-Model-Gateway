package com.example.chatllm.presentation;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.chatllm.application.ChatApplicationService;
import com.example.chatllm.presentation.dto.ChatRequest;
import com.example.chatllm.presentation.dto.ChatResponse;
import com.example.chatllm.presentation.dto.LlmResult;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/ai")
public class ChatController {

  private final ChatApplicationService service;

  public ChatController(ChatApplicationService service) {
    this.service = service;
  }

  @PostMapping("/chat")
  public ChatResponse chat(
      @Valid @RequestBody ChatRequest request) {

    LlmResult result = service.ask(
        request.model(),
        request.question());

    return new ChatResponse(
        result.text(),
        result.provider(),
        result.model());
  }
}