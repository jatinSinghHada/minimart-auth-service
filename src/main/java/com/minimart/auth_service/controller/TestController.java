package com.minimart.auth_service.controller;

import java.util.Map;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test")
public class TestController {

    @GetMapping("/secure")
    public Map<String, Object> secureApi(Authentication authentication) {

        return Map.of(
                "message", "You have accessed a protected API",
                "username", authentication.getName(),
                "authorities", authentication.getAuthorities()
        );
    }
}