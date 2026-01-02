package com.example.demo.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
public class StatusMessage {
    private String username;
    private boolean online;
    private LocalDateTime lastSeen;

    public StatusMessage(String username, boolean online, LocalDateTime lastSeen) {
            this.username = username;
            this.online = online;
            this.lastSeen = lastSeen;
    }
    // getters and setters
}
