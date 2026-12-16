package com.sample.multiagent.shop;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class CustomerTools {
    private List<Customer> customerList = List.of(
            new Customer("1","Atharva","atharvaswankhade@gmail.com",true),
            new Customer("2","Dhanlaxmi","atharvaswankhade@gmail.com",true),
            new Customer("3","Bhakti","atharvaswankhade@gmail.com",false)
            );

    @Tool(description = "This Method Help to get a Customer Details that consist Customer ID, Name, email and vip customer or not")
    private Customer getCustomer(@ToolParam(description = "We need to provide a String Customer ID to Fetch Customer") String id) {
           return  customerList.stream()
                   .filter((x)-> x.id().equals(id))
                    .findFirst()
                   .orElse(null);
    }
}
