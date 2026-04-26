package com.PatientService.controller;


import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
public class AuthController {

    @GetMapping("/login-info")
    public Map<String, String> loginInfo() {
        Map<String, String> response = new LinkedHashMap<>();
        response.put("message", "Use /oauth2/authorization/google to log in");
        return response;
    }

    @GetMapping("/api/me")
    public Map<String, Object> currentUser(@AuthenticationPrincipal OidcUser user) {
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("name", user.getFullName());
        response.put("email", user.getEmail());
        response.put("picture", user.getPicture());
        response.put("claims", user.getClaims());
        return response;
    }
}
