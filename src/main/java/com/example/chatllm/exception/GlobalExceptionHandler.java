package com.example.chatllm.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

  private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

  @ExceptionHandler(LlmProviderException.class)
  public ResponseEntity<ProblemDetail> handleProviderError(
      LlmProviderException exception) {

    log.error("LLM provider error", exception);

    ProblemDetail problem = ProblemDetail.forStatus(HttpStatus.BAD_GATEWAY);
    String msg = exception.getMessage() != null ? exception.getMessage() : "AI provider unavailable";
    problem.setTitle("AI provider unavailable");
    problem.setDetail(
        "No ha sido posible completar la solicitud de IA. " + msg);

    return ResponseEntity
        .status(HttpStatus.BAD_GATEWAY)
        .body(problem);
  }
}
