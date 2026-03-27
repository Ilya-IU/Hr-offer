package com.service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class TestController {

    @GetMapping("/")
    public Map<String, String> root() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "OK");
        response.put("message", "Offer Service is running");
        return response;
    }

    @GetMapping("/ping")
    public String ping() {
        return "pong";
    }
}