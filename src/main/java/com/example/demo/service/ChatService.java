package com.example.demo.service;

import com.example.demo.dto.ChatSummaryDto;
import com.example.demo.model.Message;
import com.example.demo.model.User;
import com.example.demo.repo.MessageRepository;
import com.example.demo.repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ChatService {

    private UserRepository userRepository;
  private MessageRepository messageRepository;
    public ChatService(UserRepository userRepository, MessageRepository messageRepository) {
        this.userRepository = userRepository;
        this.messageRepository = messageRepository;
    }
    public List<ChatSummaryDto> getUserChats(String username) {
        User user=userRepository.findByUsername(username).orElse(null);
        List<Message> messages = messageRepository.findBySenderOrReceiver(user,user);

        Map<String, Message> latestMessages = new HashMap<>();

        for (Message msg : messages) {
            String peer = msg.getSender().getUsername().equals(username)
                    ? msg.getReceiver().getUsername()
                    : msg.getSender().getUsername();

            // لو فيه رسالة أحدث، خزنها
            if (!latestMessages.containsKey(peer) ||
                    msg.getTimestamp().isAfter(latestMessages.get(peer).getTimestamp())) {
                latestMessages.put(peer, msg);
            }
        }

        return latestMessages.values().stream()
                .map(m -> new ChatSummaryDto(
                        m.getSender().getUsername().equals(username)
                                ? m.getReceiver().getUsername()
                                : m.getSender().getUsername(),
                        m.getContent(),
                        m.getTimestamp()
                ))
                .toList();
    }


}
