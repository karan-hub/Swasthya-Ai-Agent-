package com.Sai.starting.Controller;

import com.Sai.starting.Response.RemedyResponse;
import com.Sai.starting.Service.ChatService;
import org.jspecify.annotations.Nullable;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/remedies")
public class RemedyController {

    private final ChatService chatService;

    public RemedyController(ChatService chatService) {
        this.chatService = chatService;
    }

    @GetMapping(value = "/ask", produces = MediaType.APPLICATION_JSON_VALUE)
    public @Nullable RemedyResponse askSymptom(@RequestParam String symptoms) {
        return chatService.getRemedy(symptoms);
    }
}
