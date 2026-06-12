package com.dummy.producer.dto;

import java.math.BigDecimal;

public record PaymentEvent(
        String paymentId,
        String customerId,
        String loanAccountNumber,
        BigDecimal amount,
        String paymentStatus
) {
}