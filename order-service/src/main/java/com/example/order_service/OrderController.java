package com.example.order_service;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final RestTemplate restTemplate = new RestTemplate();

    @GetMapping("/{userId}")
    public String getOrders(@PathVariable int userId) {

        String user = restTemplate.getForObject(
            "http://localhost:8080/users/" + userId,
            String.class
        );

        return "Orders for: " + user;
    }
}