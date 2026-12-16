package com.sample.multiagent.shop;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Component
public class OrderTools {
    private List<Order> orderList = List.of(
            new Order("1", "101", "Laptop", 53000.00, "Shipping", LocalDate.of(2025, 3, 15)),
            new Order("2", "102", "Smartphone", 25000.00, "Delivered", LocalDate.of(2025, 3, 10)),
            new Order("3", "103", "Headphones", 2500.00, "Processing", null)
    );

    @Tool(description = "This is an Methods that help to fetch Order Details which Placed by Customer")
    public Order placeOrder(@ToolParam(description = "It take String order id") String id) {
        return orderList.stream()
                .filter(x->x.id().equals(id))
                .findFirst()
                .orElse(null);
    }
}
