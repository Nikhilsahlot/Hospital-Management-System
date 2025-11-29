package com.nikhil.project.hospitalManagement.service;

import com.nikhil.project.hospitalManagement.dto.AppointmentEventDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class KafkaConsumerService {

    @KafkaListener(topics = "appointment-events", groupId = "hms-group")
    public void consumeAppointmentEvent(AppointmentEventDto event) {
        log.info("Consumed appointment event from Kafka: {}", event);
        // TODO: integrate JavaMailSender to send emails/sms in future. For demo, logging is enough.
    }
}
