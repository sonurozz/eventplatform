package com.ozen.eventplatform.userservice.user.api;

import com.ozen.eventplatform.userservice.user.dto.AuthResponse;
import com.ozen.eventplatform.userservice.user.dto.LoginRequest;
import com.ozen.eventplatform.userservice.user.dto.RegisterRequest;
import com.ozen.eventplatform.userservice.user.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest registerReq) {
        var id = userService.register(registerReq);
        return ResponseEntity.ok(Map.of("userId",id));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest loginReq) {
        String token = userService.login(loginReq);
        return ResponseEntity.ok(new AuthResponse(token,"Bearer"));
    }
}