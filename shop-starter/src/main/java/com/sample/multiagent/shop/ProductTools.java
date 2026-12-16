package com.sample.multiagent.shop;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ProductTools {

    private List<Product> productList = List.of(
            new Product("Laptop", 53000.00, 10, 2,
                    "HP Laptop with Intel i5 processor, 16GB RAM and 512GB SSD"),

            new Product("Smartphone", 25000.00, 20, 3,
                    "Samsung smartphone with 8GB RAM and 128GB storage"),

            new Product("Headphones", 2500.00, 50, 5,
                    "Wireless Bluetooth headphones with noise cancellation"),

            new Product("Keyboard", 1500.00, 30, 4,
                    "Mechanical RGB gaming keyboard")
    );

    @Tool(description = "Fetch product details including name, price, available stock, maximum quantity per order and description")

    private Product getProduct(
            @ToolParam(description = "Provide the product name to fetch its details")
            String name) {

        return productList.stream()
                .filter(p -> p.name().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }
}
