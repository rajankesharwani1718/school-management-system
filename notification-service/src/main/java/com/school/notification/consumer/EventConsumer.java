package com.school.notification.consumer;

import com.school.notification.entity.Notification;
import com.school.notification.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class EventConsumer {
    private final NotificationRepository repository;
    
    @KafkaListener(topics = "student-events", groupId = "notification-group")
    public void consumeStudentEvent(String message) {
        Notification notification = new Notification();
        notification.setMessage(message);
        notification.setType("STUDENT_EVENT");
        repository.save(notification);
    }
}
