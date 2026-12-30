package com.example.RagApplication.controller;

import com.example.RagApplication.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/api/v1")
public class ChatController {

    @Autowired
    private ChatService chatService;


     @GetMapping("/chat")
    public ResponseEntity<Flux<String>> response(@RequestParam String message,@RequestParam String sessionId){
         return ResponseEntity.ok(chatService.response(message,sessionId));
     }
}
