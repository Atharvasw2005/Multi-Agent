package com.sample.multiagent.shop;

import java.time.LocalDate;
import java.util.Locale;

public record Order(
        String id,
        String customerId,
        String product,
        double price,
        String status,
        LocalDate deliveredOn
) {
}
