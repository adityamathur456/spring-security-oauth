package com.security.oauth.controller;

import com.security.oauth.entity.UserData;
import com.security.oauth.repository.UserRepository;
import com.security.oauth.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public String home() {
        return """
                Public Home
                
                Login Using : localhost:8080/oauth2/authorization/google
                """;
    }

    @GetMapping("/profile")
    public Map<String, Object> profile(@AuthenticationPrincipal OidcUser oidcUser) {
        UserData user = userService
                .findByProviderAndSubject("google", oidcUser.getSubject())
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found with Google provider and subject: " + oidcUser.getSubject()));

        Map<String, Object> response = new HashMap<>();

        response.put("internalUserId", user.getId());
        response.put("provider",user.getProvider());
        response.put("subject", oidcUser.getSubject());
        response.put("name", oidcUser.getClaimAsString("name"));
        response.put("email", oidcUser.getClaimAsString("email"));

        return response;
    }
}
