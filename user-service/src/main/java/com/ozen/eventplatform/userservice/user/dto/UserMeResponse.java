package com.ozen.eventplatform.userservice.user.dto;

import java.util.UUID;

public record UserMeResponse(
        UUID id,
        String fullName,
        String email
) {}