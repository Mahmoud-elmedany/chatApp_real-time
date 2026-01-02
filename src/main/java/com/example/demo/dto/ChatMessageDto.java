package com.example.demo.dto;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class ChatMessageDto {
    private String senderUsername;
    private String receiverUsername;
    private String content;
    private String timestamp; // optional for UI
}
