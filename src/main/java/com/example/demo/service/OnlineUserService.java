package com.example.demo.service;

import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class OnlineUserService {
    private final Map<String, Boolean> onlineUsers = new ConcurrentHashMap<>();

    public void setOnline(String username, boolean online) {
        onlineUsers.put(username, online);
    }

    public boolean isOnline(String username) {
        return onlineUsers.getOrDefault(username, false);
    }

    public Map<String, Boolean> getAll() {
        return onlineUsers;
    }
}
