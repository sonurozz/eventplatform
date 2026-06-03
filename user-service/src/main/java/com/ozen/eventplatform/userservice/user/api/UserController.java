package com.ozen.eventplatform.userservice.user.api;


import com.ozen.eventplatform.userservice.user.dto.UserMeResponse;
import com.ozen.eventplatform.userservice.user.service.UserService;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;


@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/me")
    public UserMeResponse me(Authentication authentication) {
        String userId = (String) authentication.getPrincipal();
        var user = userService.getById(userId);
        return new UserMeResponse(user.getId(), user.getFullName(), user.getEmail());
    }

    @GetMapping("/all")
    public ResponseEntity<List<UserMeResponse>> getAll(){
        return ResponseEntity.ok(userService.findAllUsers());
    }
}
