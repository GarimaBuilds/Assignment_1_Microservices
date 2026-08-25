package com.assignment.customer.dto;

public record CustomerResponse(
        String customerId,
        String name,
        String status
) {
}
