package com.blog.Blop_App_Api.payload.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserRequest {
    @NotBlank(message = "User name must not be blank")
    private String name;
    @NotBlank(message = "User username must not be blank")
    private String username;
    @NotBlank(message = "User email must not be blank")
    private String email;
    @NotBlank( message = "User password must not be blank")
    @Size(min = 6, message = "Password must have at least 6 characters")
    private String password;

}
