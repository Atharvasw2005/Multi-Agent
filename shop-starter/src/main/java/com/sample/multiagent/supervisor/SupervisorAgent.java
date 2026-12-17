package com.sample.multiagent.supervisor;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

import java.util.logging.Level;
import java.util.logging.Logger;

@Component
public class SupervisorAgent {
    final String INSTRUCTION = """
        You are the support supervisor for an online shop.

        You do not know any order, product or policy details yourself.

        Your main job is to ask the right specialist for each part of the customer's message.

        If the message has several questions, ask each specialist that is needed.

        Then write one short, friendly reply that combines their answers.

        If no specialist fits, say you can only help with orders, returns and products.
        """;

    private final ChatClient chatClient;
    private final SpecialistTools specialistTools;
    private final Logger log = Logger.getLogger(SupervisorAgent.class.getName());


    SupervisorAgent(ChatClient.Builder chatClient, SpecialistTools specialistTools) {
        this.chatClient = chatClient.defaultSystem(INSTRUCTION).build();
        this.specialistTools = specialistTools;
    }

    public String handler(String message) {
        log.log(Level.INFO, "SupervisorAgent handler: " + message);

        return chatClient.prompt()
                .tools(specialistTools)
                .user(message)
                .call()
                .content();
    }
}
