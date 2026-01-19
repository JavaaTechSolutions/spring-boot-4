package com.jts.rest_clinet_demo.config;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.client.RestClient;

import java.util.List;

public class TraditionalRestClinetApproach {

    private final RestClient client;

    public TraditionalRestClinetApproach(RestClient.Builder builder) {
        this.client = builder
                .baseUrl("https://jsonplaceholder.typicode.com")
                .build();
    }

    public List<User> findAll() {
        return client.get()
                .uri("/posts")
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});
    }

    public User findById(Integer id) {
        return client.get()
                .uri("/posts/{id}", id)
                .retrieve()
                .body(User.class);
    }
}
