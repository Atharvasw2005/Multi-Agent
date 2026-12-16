package com.basics.springai.Tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class OrderTools {
    private final Map<String,String> orders =
            Map.of(
                    "1001","Wireless HeadPhone",
                    "1002","Phone"
            );

    @Tool(description = "This is an Methods to take Order Information present in Database and it return order Details")
    public String lookUpOrder(@ToolParam(description = "It take String Order ID  for ex: 1001, 1002") String order){
        return orders.getOrDefault(order.trim(),"Order Not Found");
    }
}
