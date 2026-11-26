package com.example.chatllm.application;

import org.springframework.stereotype.Service;

import com.example.chatllm.domain.LlmPrompt;
import com.example.chatllm.domain.LlmResult;
import com.example.chatllm.routing.ModelRouter;

@Service
public class ChatApplicationService {

        private static final String SYSTEM_PROMPT = """
                        Eres un asistente especializado
                        en ingeniería de software.

                        Responde con rigor técnico,
                        claridad y ejemplos cuando sea necesario.
                        """;
        private final ModelRouter modelRouter;

        public ChatApplicationService(ModelRouter modelRouter) {
                this.modelRouter = modelRouter;
        }

        public LlmResult ask(String model, String question) {
                LlmPrompt prompt = new LlmPrompt(SYSTEM_PROMPT, question);

                return modelRouter.generate(model, prompt);
        }
}
