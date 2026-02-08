package com.abinash.user_service.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UserRequest(@NotBlank(message = "name should not be blank") String name,@NotBlank @Email String email) {
}
