package com.sample.multiagent.Agents;

import com.sample.multiagent.shop.OrderTools;
import com.sample.multiagent.shop.ProductTools;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class ProductsAgent {
    private static final Logger log = LoggerFactory.getLogger(ProductsAgent.class);

    private final ChatClient chatClient;
    private final ProductTools productTools;

    private static final String INSTRUCTIONS = """
        You are the products specialist for an online shop.
        You answer questions about products, prices and stock.
        Always use the findProduct tool to get real product details. Never guess.
        Only if the message also asks about something else, such as orders or returns,
        you can only look things up and explain. Never offer to do something yourself.
        Keep the answer short and friendly.
        """;

    public ProductsAgent(ChatClient.Builder chatClient, ProductTools  productTools) {
            this.chatClient = chatClient.defaultSystem(INSTRUCTIONS).build();
            this.productTools =  productTools;
    }

    public String answer(String question) {
        log.info("[Product Agent] Answer of a Question {}", question);
        return chatClient.prompt()
                .user(question)
                .tools(productTools)
                .call()
                .content();
    }
}
