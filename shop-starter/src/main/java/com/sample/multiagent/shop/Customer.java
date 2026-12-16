package com.sample.multiagent.shop;

public record Customer(
        String id,
        String name,
        String email,
        boolean vip
) {
}
