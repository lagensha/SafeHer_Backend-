package org.government.Authentication.Controller;

import org.government.Authentication.DTO.ChatDTO;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class ChatController {
    @MessageMapping("/sendMessage")
    @SendTo("/topic/messages")
    public ChatDTO sendMessage(ChatDTO chatDTO) {
        return chatDTO;
    }
}
