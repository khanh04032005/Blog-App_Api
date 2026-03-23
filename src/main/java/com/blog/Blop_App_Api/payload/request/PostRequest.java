package com.blog.Blop_App_Api.payload.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PostRequest {
    @NotBlank(message = "Post title must not be empty")
    private String title;
    @Size(min = 2, message = "Post description should have at least 2 characters")
    private String description;
    @Size(min = 2, message = "Post content should have at least 2 characters")
    private String content;
    private Long userId;
    private Long categoryId;
}
