package com.example.chatllm;

import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.chatllm.application.ChatApplicationService;
import com.example.chatllm.domain.LlmGateway;
import com.example.chatllm.presentation.dto.LlmResult;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

@ExtendWith(MockitoExtension.class)
class ChatllmApplicationTests {

	@Mock
	private LlmGateway llmGateway;

	@InjectMocks
	private ChatApplicationService service;

	@Test
	void shouldGenerateAnAnswer() {

		// Arrange
		String question = "What is RAG?";
		String expected = "RAG is Retrieval Augmented Generation";
		String model = "gemini-fast";

		Mockito.when(llmGateway.generate(question))
				.thenReturn(expected);

		// Act
		LlmResult result = service.ask(model, question);

		// Assert
		Assertions.assertEquals(expected, result);

		Mockito.verify(llmGateway).generate(question);
	}
}