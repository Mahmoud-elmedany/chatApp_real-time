package com.example.demo.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class StatusDto {
    private String username;
    private boolean online;

    public StatusDto(String username, boolean online) {
        this.username = username;
        this.online = online;
    }

    // getters
}