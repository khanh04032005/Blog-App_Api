package com.blog.Blop_App_Api.payload.request;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoryRequest {

    @NotBlank(message = "Category name must not be empty")
    @Size(min = 2, message = "Category name must be at least 2 characters")
    private String name;
    @NotBlank(message = "Category description must not be empty")
    @Size(min = 6, message = "Category description must be at least 6 characters")
    private String description;
}
