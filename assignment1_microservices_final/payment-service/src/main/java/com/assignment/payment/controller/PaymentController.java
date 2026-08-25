package com.assignment.payment.controller;

import com.assignment.payment.client.CustomerClient;
import com.assignment.payment.dto.CustomerResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final CustomerClient customerClient;

    public PaymentController(CustomerClient customerClient) {
        this.customerClient = customerClient;
    }

    @GetMapping("/validate/{customerId}")
    public String validatePayment(@PathVariable String customerId) {

        CustomerResponse customer = customerClient.getCustomer(customerId);

        if ("ACTIVE".equalsIgnoreCase(customer.status())) {
            return "Customer " + customer.customerId() + " is eligible for payment";
        }

        return "Customer " + customer.customerId() + " is not eligible for payment";
    }
}
