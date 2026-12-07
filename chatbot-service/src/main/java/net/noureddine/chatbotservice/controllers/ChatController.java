
package net.noureddine.chatbotservice.controllers;

import lombok.RequiredArgsConstructor;
import net.noureddine.chatbotservice.services.ChatService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;

    @PostMapping
    public Map<String, String> chat(@RequestBody Map<String, String> request) {

        String message = request.get("message");

        return Map.of("response", chatService.chat(message));
    }
}
