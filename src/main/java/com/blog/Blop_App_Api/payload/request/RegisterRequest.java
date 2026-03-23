package com.blog.Blop_App_Api.payload.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegisterRequest {
    @NotBlank(message = "Name must not be empty")
    private String name;
    @NotBlank(message = "Email must not be empty")
    private String username;
    @NotBlank(message = "Email must not be empty")
    private String email;
    @Size(min = 6, message = "Password must have at least 6 characters")
    private String password;
}
