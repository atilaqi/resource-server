package com.example.resourceserver.web;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

    @GetMapping
    public Map<String, Object> getMessages(Authentication authentication) {
        Jwt jwt = (Jwt) authentication.getPrincipal();

        List<String> authorities = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .toList();

        return Map.of(
                "message", "Hello from Resource Server!",
                "subject", jwt.getSubject(),
                "scopes", jwt.getClaimAsString("scope"),
                "authorities", authorities
        );
    }

    @PostMapping
    public Map<String, Object> createMessage(@RequestBody Map<String, Object> payload,
                                             Authentication authentication) {
        Jwt jwt = (Jwt) authentication.getPrincipal();

        return Map.of(
                "status", "created",
                "by", jwt.getSubject(),
                "payload", payload
        );
    }
}