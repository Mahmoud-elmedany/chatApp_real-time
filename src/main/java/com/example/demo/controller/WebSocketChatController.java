package com.example.demo.controller;
import com.example.demo.dto.ChatMessageDto;
import com.example.demo.model.Message;
import com.example.demo.model.StatusMessage;
import com.example.demo.model.TypingMessage;
import com.example.demo.service.MessageService;
import com.example.demo.service.OnlineUserService;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
@Controller
public class WebSocketChatController {
    private final OnlineUserService onlineUserService;
    private final SimpMessagingTemplate messagingTemplate;
    private final MessageService messageService;
    public WebSocketChatController(OnlineUserService onlineUserService, SimpMessagingTemplate messagingTemplate, MessageService messageService)
    {
        this.onlineUserService = onlineUserService;
        this.messagingTemplate = messagingTemplate;
        this.messageService = messageService;
    }
    // Client sends to /app/chat.send
    @MessageMapping("/chat.send")
    public void processMessage(ChatMessageDto payload, Authentication auth) {
        System.out.println(payload.getSenderUsername()+"مش هيطبع اليوزر بتاع السيندر عشان انا مش باعته ولا هيعمل عليه بانندنج");
        // Enforce sender identity from session
        String sender = auth != null ? auth.getName() : payload.getSenderUsername();
        Message saved = messageService.saveMessage(sender, payload.getReceiverUsername(), payload.getContent());

        ChatMessageDto outbound = new ChatMessageDto();
        outbound.setSenderUsername(sender);
        outbound.setReceiverUsername(payload.getReceiverUsername());
        outbound.setContent(saved.getContent());
        outbound.setTimestamp(saved.getTimestamp().toString());

        // Send to receiver's personal queue
        messagingTemplate.convertAndSendToUser(
                payload.getReceiverUsername(),
                "/queue/messages",
                outbound
        );

        // Echo back to sender so they see their own message instantly
        messagingTemplate.convertAndSendToUser(
                sender,
                "/queue/messages",
                outbound
        );
    }
    @MessageMapping("/status.update")
    public void updateStatus(StatusMessage status)
    {
        System.out.println(status.isOnline());
        onlineUserService.setOnline(status.getUsername(),status.isOnline());
        messagingTemplate.convertAndSend("/topic/status", status);
    }



    @MessageMapping("/typing")
    public void handleTyping(TypingMessage msg) {
        messagingTemplate.convertAndSendToUser(
                msg.getTo(), "/queue/typing", msg
        );
    }


}
