package com.ozen.eventplatform.userservice.user.dto;

public record AuthResponse(
        String accessToken,
        String tokenType
) {}