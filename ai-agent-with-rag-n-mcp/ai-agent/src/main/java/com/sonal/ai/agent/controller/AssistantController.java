package com.sonal.ai.agent.controller;

import lombok.AllArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/assistant")
@AllArgsConstructor
public class AssistantController {

    private final ChatClient chatClient;

    @GetMapping("/{user}")
    String assistant(@PathVariable String user, @RequestParam String question) {
        return this.chatClient
                .prompt(question)
                .call()
                .content();
    }

}
