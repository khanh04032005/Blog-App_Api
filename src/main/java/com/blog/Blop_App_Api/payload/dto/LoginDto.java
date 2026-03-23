package com.blog.Blop_App_Api.payload.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginDto {
    @NotBlank(message = "Username Or Email must not be empty")
    private String usernameOrEmail;
    @NotBlank(message = "Password must not be empty")
    private String password;
}
