package com.example.demo.service;
import com.example.demo.model.Message;
import com.example.demo.model.User;
import com.example.demo.repo.MessageRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MessageService {

    private final MessageRepository messageRepository;
    private final UserService userService;

    public MessageService(MessageRepository messageRepository, UserService userService) {
        this.messageRepository = messageRepository;
        this.userService = userService;
    }

    public Message saveMessage(String senderUsername, String receiverUsername, String content) {
        User sender = userService.findByUsernameOrThrow(senderUsername);
        User receiver = userService.findByUsernameOrThrow(receiverUsername);
        Message m = new Message();
        m.setSender(sender);
        m.setReceiver(receiver);
        m.setContent(content);
        m.setTimestamp(LocalDateTime.now());
        return messageRepository.save(m);
    }

    public List<Message> getConversation(String username1, String username2) {
        User u1 = userService.findByUsernameOrThrow(username1);
        User u2 = userService.findByUsernameOrThrow(username2);
        List<Message> forward = messageRepository.findBySenderAndReceiverOrderByTimestampAsc(u1, u2);
        List<Message> backward = messageRepository.findBySenderAndReceiverOrderByTimestampAsc(u2, u1);
        forward.addAll(backward);
        forward.sort((a, b) -> a.getTimestamp().compareTo(b.getTimestamp()));
        return forward;
    }
}
