package com.example.demo.repo;

import com.example.demo.model.Message;
import com.example.demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MessageRepository extends JpaRepository<Message, Long> {
    List<Message> findBySenderAndReceiverOrderByTimestampAsc(User sender, User receiver);
    List<Message> findBySenderIdOrReceiverIdOrderByTimestampAsc(Long sender, Long receiver);
    List<Message> findBySenderOrReceiver(User sender, User receiver);
}
