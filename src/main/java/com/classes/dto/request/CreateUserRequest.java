package com.classes.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateUserRequest(

    @NotBlank(message = "Name is required")
    @Size(min=5, max=200, message = "Name exceed min(5)/max(200) lenght")
    String name,

    @NotBlank(message = "email is required")
    @Email( message = "Invalid email format")
    @Size(max=200, message = "email is too long (200)" )
    String email,

    @NotBlank(message = "password is required")
    @Size(min = 8, max = 200, message =  "Password doesn't meet requirements")
    String password
) {

}
