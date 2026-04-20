package com.example.demo.service;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.HashMap;
import java.util.Map;

@Service
public class AppService {

    public void executeFlow() {

        WebClient client = WebClient.create();

        Map<String, String> request = new HashMap<>();
        request.put("name", "Aryan Bagul");
        request.put("regNo", "0207");
        request.put("email", "prembagul13@email.com");

        String response = client.post()
                .uri("https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(String.class)
                .block();

        System.out.println("Response: " + response);
    }
}