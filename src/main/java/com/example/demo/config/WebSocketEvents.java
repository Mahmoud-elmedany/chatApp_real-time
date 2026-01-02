package com.example.demo.config;

import com.example.demo.dto.StatusDto;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionConnectEvent;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;

import java.time.LocalDateTime;

@Component
public class WebSocketEvents {
    @Autowired
    private UserService userService;
    private final OnlineUsers onlineUsers;
    private final SimpMessagingTemplate messagingTemplate;

    public WebSocketEvents(OnlineUsers onlineUsers,
                           SimpMessagingTemplate messagingTemplate) {
        this.onlineUsers = onlineUsers;
        this.messagingTemplate = messagingTemplate;
    }

    //  أول ما يفتح الشات
    @EventListener
    public void handleConnect(SessionConnectEvent event) {
        Authentication auth = (Authentication) event.getUser();
        System.out.println(auth.getName());
        if (auth != null) {
            String username = auth.getName();

            onlineUsers.add(username);


            //  هنا بقى
            messagingTemplate.convertAndSend(
                    "/topic/status",
                    new StatusDto(username, true)
            );
        }
    }

    // ⚪ أول ما يقفل الصفحة
    @EventListener
    public void handleDisconnect(SessionDisconnectEvent event) {
        Authentication auth = (Authentication) event.getUser();
        if (auth != null) {
            String username = auth.getName();

            onlineUsers.remove(username);
            userService.updateLastSeen(username, LocalDateTime.now());
            messagingTemplate.convertAndSend(
                    "/topic/status",
                    new StatusDto(username, false)
            );
        }
    }
}
