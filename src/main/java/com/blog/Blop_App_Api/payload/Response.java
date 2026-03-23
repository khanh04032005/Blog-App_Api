package com.blog.Blop_App_Api.payload;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class Response <T> {
    private List<T> contents;
    private int totalPages;
    private int pageSize;
    private long totalElements;
    private boolean last;
    private int pageNo;
}
