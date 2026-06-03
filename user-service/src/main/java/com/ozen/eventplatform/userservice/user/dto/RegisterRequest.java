package com.ozen.eventplatform.userservice.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

//record - bu class yalnızca immutable data taşır
public record RegisterRequest (
    @NotBlank @Size(min = 2, max = 120) String fullname,
    @NotBlank @Email @Size(max = 190) String email,
    @NotBlank @Size(min = 8, max = 72) String password
){}
