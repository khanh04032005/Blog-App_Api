package com.blog.Blop_App_Api.service;

import com.blog.Blop_App_Api.payload.Response;
import com.blog.Blop_App_Api.payload.dto.CategoryDto;
import com.blog.Blop_App_Api.payload.request.CategoryRequest;

public interface CategoryService {
    CategoryDto createCategory(CategoryRequest categoryRequest);
    Response<CategoryDto> retrieveAllCategory(int pageNo, int pageSize, String sortBy, String sortDir);
    CategoryDto retrieveById(Long id);
    CategoryDto updateCategory(Long id, CategoryRequest categoryRequest);
    void deleteCategory(Long id);
}
