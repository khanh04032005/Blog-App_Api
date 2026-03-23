package com.blog.Blop_App_Api.service.impl;

import com.blog.Blop_App_Api.entity.Category;
import com.blog.Blop_App_Api.payload.Response;
import com.blog.Blop_App_Api.payload.dto.CategoryDto;
import com.blog.Blop_App_Api.payload.request.CategoryRequest;
import com.blog.Blop_App_Api.repository.CategoryRepository;
import com.blog.Blop_App_Api.service.CategoryService;
import com.blog.Blop_App_Api.utils.EntityFinder;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {
    private CategoryRepository categoryRepository;
    private ModelMapper mapper;

    public CategoryServiceImpl(CategoryRepository categoryRepository, ModelMapper mapper) {
        this.categoryRepository = categoryRepository;
        this.mapper = mapper;
    }

    @Override
    public CategoryDto createCategory(CategoryRequest categoryRequest) {
        Category category = mapper.map(categoryRequest, Category.class);
        Category saved = categoryRepository.save(category);
        return mapper.map(saved, CategoryDto.class);
    }

    @Override
    public Response<CategoryDto> retrieveAllCategory(int pageNo, int pageSize, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name()) ?
                Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(pageNo, pageSize, sort);
        Page<Category> categories = categoryRepository.findAll(pageable);
        List<CategoryDto> content = categories.getContent().stream().map(
                category -> mapper.map(category, CategoryDto.class)
        ).toList();
        Response<CategoryDto> response = new Response<>();
        response.setContents(content);
        response.setPageNo(pageNo);
        response.setTotalPages(categories.getTotalPages());
        response.setTotalElements(categories.getTotalElements());
        response.setLast(categories.isLast());
        response.setPageSize(pageSize);
        return response;
    }

    @Override
    public CategoryDto retrieveById(Long id) {
        Category category = EntityFinder.findCategory(id, categoryRepository);
        return mapper.map(category, CategoryDto.class);
    }

    @Override
    public CategoryDto updateCategory(Long id, CategoryRequest categoryRequest) {
        Category category = EntityFinder.findCategory(id, categoryRepository);
        if(!categoryRequest.getDescription().isEmpty()) {
            category.setDescription(categoryRequest.getDescription());
        }
        if(!categoryRequest.getName().isEmpty()) {
            category.setName(categoryRequest.getName());
        }
        Category saved = categoryRepository.save(category);
        return mapper.map(saved, CategoryDto.class);
    }

    @Override
    public void deleteCategory(Long id) {
        Category category = EntityFinder.findCategory(id, categoryRepository);
        categoryRepository.delete(category);
    }
}
