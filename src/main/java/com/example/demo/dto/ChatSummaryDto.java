package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
@Setter
@Getter
@AllArgsConstructor
public class ChatSummaryDto {
    private String peerUsername;
    private String lastMessage;
    private LocalDateTime timestamp;


    // constructor, getters
}

