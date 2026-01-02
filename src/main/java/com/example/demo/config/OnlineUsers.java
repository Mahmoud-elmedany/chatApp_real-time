package com.example.demo.config;

import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class OnlineUsers {

    private final Set<String> online = ConcurrentHashMap.newKeySet();

    public void add(String username) {
        online.add(username);
    }

    public void remove(String username) {
        online.remove(username);
    }

    public boolean isOnline(String username) {
        return online.contains(username);
    }
}