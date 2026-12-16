package com.basics.springai.Conrollers;


import com.basics.springai.Tools.OrderTools;
import com.basics.springai.agent.OrderAgent;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.*;

@RestController
public class MyController {

    private final ChatClient chatClient;
    private final OrderTools orderTools;
    private final OrderAgent  orderAgent;

    public MyController(ChatClient.Builder chatClientBuilder, OrderTools orderTools,  OrderAgent orderAgent) {
        this.chatClient = chatClientBuilder.build();
        this.orderTools = orderTools;
        this.orderAgent = orderAgent;
    }

//    @GetMapping("/api/chat/{message}")
//    public CustomerRequest chat(@PathVariable String message) {
//         return chatClient.prompt()
//                 .system("Identify Order ID and Topics related to Chat")
//                 .user(message)
////                 .tools(orderTools)
//                 .call()
////                 .content();
//                 .entity(CustomerRequest.class);
//    }

@GetMapping("/api/agents/{message}")
public String chat(@PathVariable String message) {
      return orderAgent.answer(message);
}

    private enum Topics {
        RETURN,
        STOCK,
        REPLACE
    }

    private record CustomerRequest(String orderId, Topics topics){}

}
