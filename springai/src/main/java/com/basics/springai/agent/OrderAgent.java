package com.basics.springai.agent;

import com.basics.springai.Tools.OrderTools;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

@Component
public class OrderAgent {

    private static final Logger LOG = LoggerFactory.getLogger(OrderAgent.class);
    private static final String INSTRUCTIONS =
            """
             You are the orders specialist for an online shop.
             You answer questions about order status and shipping.
             Always use the Order tool to get real order details.
             If the customer did not give an order id, ask for it.
             Keep the answer short and friendly.
            """;

    private final ChatClient chatClient;
    private final OrderTools orderTools;

    public OrderAgent(ChatClient.Builder chatClientBuilder, OrderTools orderTools) {
        this.chatClient = chatClientBuilder.defaultSystem(INSTRUCTIONS).build();
        this.orderTools = orderTools;
    }

    public String answer(String question){
        LOG.info("[OrderAgent] is starting for Question : {}", question);
        return chatClient.prompt()
                .user(question)
                .tools(orderTools)
                .call()
                .content();
    }
}

