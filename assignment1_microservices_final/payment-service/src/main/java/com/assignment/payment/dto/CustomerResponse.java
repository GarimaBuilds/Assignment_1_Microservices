package com.assignment.payment.dto;

public record CustomerResponse(
        String customerId,
        String name,
        String status
) {
}
