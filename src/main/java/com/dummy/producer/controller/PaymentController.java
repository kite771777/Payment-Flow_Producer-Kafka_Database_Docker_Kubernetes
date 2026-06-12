package com.dummy.producer.controller;


import com.dummy.producer.dto.PaymentEvent;
import com.dummy.producer.service.PaymentProducer;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentProducer producer;

    public PaymentController(PaymentProducer producer) {
        this.producer = producer;
    }

    @PostMapping
    public String createPayment(@RequestBody PaymentEvent payment) {

        producer.publish(payment);

        return "Payment Event Published";
    }
}