package com.example.demo.controller;

import com.example.demo.config.OnlineUsers;
import com.example.demo.dto.ChatSummaryDto;
import com.example.demo.model.Message;
import com.example.demo.model.StatusMessage;
import com.example.demo.service.ChatService;
import com.example.demo.service.MessageService;
import com.example.demo.service.OnlineUserService;
import com.example.demo.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/chat")
public class ChatController {
    private final ChatService chatService;
    private final OnlineUserService onlineUserService;
    private final MessageService messageService;
    private final UserService userService;
    private final OnlineUsers  onlineUsers;
    public ChatController(ChatService chatService, OnlineUserService onlineUserService, MessageService messageService, UserService userService, OnlineUsers onlineUsers)
    {
        this.chatService = chatService;
        this.onlineUserService = onlineUserService;
        this.messageService = messageService;
        this.userService = userService;
        this.onlineUsers = onlineUsers;
    }

    @GetMapping("/chats")
    public String chats(Principal principal) {
        return "chats";
    }


    @GetMapping("/list")
    public ResponseEntity<List<ChatSummaryDto>> getChats(Principal principal) {
        String username = principal.getName();
        return ResponseEntity.ok(chatService.getUserChats(username));
    }

    @GetMapping("/status")
    public ResponseEntity<StatusMessage> getStatus(@RequestParam String username) {
        boolean online = onlineUserService.isOnline(username);
        System.out.println(onlineUserService.getAll());
        LocalDateTime lastSeen = null;

        if (!online) {
            lastSeen = userService.getLastSeen(username);
        }

        return ResponseEntity.ok(new StatusMessage(username, online, lastSeen));
    }



    @GetMapping("/history")
    public List<Message> history(@RequestParam String withUser, Authentication auth) {
        String me = auth.getName();
        return messageService.getConversation(me, withUser);
    }



}
