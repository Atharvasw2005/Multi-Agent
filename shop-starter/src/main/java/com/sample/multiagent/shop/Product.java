package com.sample.multiagent.shop;

public record Product(
        String name,
        double price,
        int inStock,
        int maxPerOrder,
        String description
) {
}
