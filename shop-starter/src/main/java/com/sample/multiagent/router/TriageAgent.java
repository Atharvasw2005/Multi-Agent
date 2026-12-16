package com.sample.multiagent.router;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

@Component
public class TriageAgent {
    private static final String INSTRUCTIONS = """
        You sort customer messages for an online shop into one category:
        - ORDERS: order status, tracking, shipping, delivery
        - RETURNS: returning an item, refunds, cancellations
        - PRODUCTS: product details, prices, stock
        - UNKNOWN: anything else

        If the message covers several categories, pick the one it asks about most.
        Give a one-sentence reason for your choice.
        """;

    private final ChatClient chatClient;
    private final Logger logger =  LoggerFactory.getLogger(TriageAgent.class);

    public TriageAgent(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.defaultSystem(INSTRUCTIONS).build();
    }

    public Triage answer(String message) {

        logger.info("[TriageAgent] Answer message: " + message);
        return chatClient.prompt()
                .user(message)
                .call()
                .entity(Triage.class);
    }

}
