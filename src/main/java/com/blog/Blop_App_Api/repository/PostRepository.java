package com.blog.Blop_App_Api.repository;

import com.blog.Blop_App_Api.entity.Comment;
import com.blog.Blop_App_Api.entity.Post;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {
    Page<Post> findByUserId(Long userId, Pageable pageable);
    Page<Post> findByCategoryId(Long categoryId, Pageable pageable);

}
