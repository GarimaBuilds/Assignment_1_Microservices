package com.assignment.customer.controller;

import com.assignment.customer.dto.CustomerResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    @GetMapping("/{customerId}")
    public ResponseEntity<CustomerResponse> getCustomer(@PathVariable String customerId) {

        if ("C101".equalsIgnoreCase(customerId)) {
            return ResponseEntity.ok(
                    new CustomerResponse("C101", "Rahul", "ACTIVE")
            );
        }

        return ResponseEntity.notFound().build();
    }
}
