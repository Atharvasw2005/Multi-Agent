package com.sample.multiagent.router;

public record RouterResponse(
        Category routedTo,
        String reason,
        String answer) {
}
