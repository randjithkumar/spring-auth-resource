package com.myapp.resourceserver.service;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @GetMapping("/public")
    public String publicApi() {
        return "Public API";
    }

    @GetMapping("/secure")
    public String secureApi(Authentication auth) {
        return "Secure API accessed by " + auth.getName();
    }
}
