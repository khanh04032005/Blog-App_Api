package com.blog.Blop_App_Api.repository;

import com.blog.Blop_App_Api.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
