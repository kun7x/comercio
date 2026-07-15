package com.example.comercio.controller;

import com.example.comercio.security.CustomUserDetails;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/me")
    public CustomUserDetails me(
            @AuthenticationPrincipal CustomUserDetails user
    ) {
        return user;
    }

}