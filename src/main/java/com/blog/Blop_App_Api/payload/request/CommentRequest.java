package com.blog.Blop_App_Api.payload.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CommentRequest {
    private Long id;
    @NotBlank(message = "Comment name must not be empty")
    private String name;
    @Email(message = "Email is not valid")
    private String email;
    @Size(min = 2, message = "Comment Body should have at least 2 characters")
    private String body;
    private Long postId;
}
