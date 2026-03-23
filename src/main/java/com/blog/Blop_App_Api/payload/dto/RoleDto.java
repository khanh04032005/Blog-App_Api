package com.blog.Blop_App_Api.payload.dto;

import jakarta.validation.constraints.NotBlank;

public class RoleDto {
    private Long id;
    @NotBlank(message = "User username must not be blank")
    private String name;
}
