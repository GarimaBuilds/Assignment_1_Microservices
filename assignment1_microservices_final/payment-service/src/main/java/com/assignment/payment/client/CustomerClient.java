package com.assignment.payment.client;

import com.assignment.payment.dto.CustomerResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class CustomerClient {

    private final RestClient restClient;

    public CustomerClient(RestClient.Builder restClientBuilder) {
        this.restClient = restClientBuilder
                .baseUrl("http://localhost:8081")
                .build();
    }

    public CustomerResponse getCustomer(String customerId) {
        return restClient.get()
                .uri("/api/customers/{customerId}", customerId)
                .retrieve()
                .body(CustomerResponse.class);
    }
}
