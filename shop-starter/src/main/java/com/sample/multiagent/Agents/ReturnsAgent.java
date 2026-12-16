package com.sample.multiagent.Agents;

import com.sample.multiagent.shop.OrderTools;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class ReturnsAgent {
    private static final Logger log = LoggerFactory.getLogger(ReturnsAgent.class);

    private ChatClient chatClient;
    private OrderTools orderTools;

    private  String INSTRUCTIONS = """
        You are the returns specialist for an online shop.
        You answer questions about returns and refunds.

        Return policy:
        - Items can be returned within 30 days of delivery.
        - Orders that are not delivered yet cannot be returned. They can be cancelled.
        - Refunds go back to the original payment method within 5 business days.

        Use only this policy. Never add steps, conditions or details that are not listed here.

        Today's date is {today}.
        Always use the Order tool to check the delivery date before answering.
        If the customer did not give an order ID, ask for it.
        Keep answer Short and Friendly
        """;

    public ReturnsAgent(ChatClient.Builder chatClient, OrderTools orderTools) {
            this.chatClient = chatClient.defaultSystem(INSTRUCTIONS).build();
            this.orderTools = orderTools;
    }

    public String answer(String question) {
        log.info("[Return Agent] Answer of a Question {}", question);
        return chatClient.prompt()
                .system("Today Date is " + LocalDate.now())
                .user(question)
                .tools(orderTools)
                .call()
                .content();
    }
}
