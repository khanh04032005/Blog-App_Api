package com.blog.Blop_App_Api.utils;

import com.blog.Blop_App_Api.entity.*;
import com.blog.Blop_App_Api.exception.ResourceNotFoundException;
import com.blog.Blop_App_Api.repository.*;

public class EntityFinder {
    public static User findUser(Long id, UserRepository userRepository) {
        User user = userRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("User", "Id", id.toString())
        );
        return user;
    }

    public static Role findRole(Long id, RoleRepository roleRepository) {
        Role role = roleRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Role", "Id", id.toString())
        );
        return role;
    }
    public static Post findPost(Long postId, PostRepository postRepository) {
        Post post = postRepository.findById(postId).orElseThrow(
                () -> new ResourceNotFoundException("Post", "id", postId.toString())
        );
        return post;
    }

    public static Comment findComment(Long commentId, CommentRepository commentRepository) {
        Comment comment = commentRepository.findById(commentId).orElseThrow(
                () -> new ResourceNotFoundException("Comment", "id", commentId.toString())
        );
        return comment;
    }

    public static Category findCategory(Long commentId, CategoryRepository categoryRepository) {
        Category category = categoryRepository.findById(commentId).orElseThrow(
                () -> new ResourceNotFoundException("Category", "id", commentId.toString())
        );
        return category;
    }
}

