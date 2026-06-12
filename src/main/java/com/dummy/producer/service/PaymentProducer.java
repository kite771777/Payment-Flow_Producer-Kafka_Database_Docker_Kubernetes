package com.dummy.producer.service;

import com.dummy.producer.dto.PaymentEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class PaymentProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;

    public PaymentProducer(
            KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish(PaymentEvent payment) {

        String message =
                payment.paymentId() + "," +
                        payment.customerId() + "," +
                        payment.loanAccountNumber() + "," +
                        payment.amount() + "," +
                        payment.paymentStatus();

        kafkaTemplate.send(
                "payment-events",
                payment.customerId(),
                message
        );
        System.out.println(
                "Sent : " + message
        );
    }
}
