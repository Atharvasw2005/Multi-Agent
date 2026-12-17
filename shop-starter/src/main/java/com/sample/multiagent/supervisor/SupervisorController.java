package com.sample.multiagent.supervisor;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/supervisor")
public class SupervisorController {

    private final SupervisorAgent  supervisorAgent;

    SupervisorController(SupervisorAgent supervisorAgent) {
        this.supervisorAgent = supervisorAgent;
    }

    @GetMapping("/ask")
    public String ask(@RequestParam String message){
        return supervisorAgent.handler(message);
    }
}
