package com.dummy.producer.service;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;

    public OrderProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish(String message) {

        kafkaTemplate.send(
                "topic_51",
                "user-102",
                message
        );

        System.out.println(
                "Sent : " + message
        );
    }
}
