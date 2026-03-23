package com.blog.Blop_App_Api.service;

import com.blog.Blop_App_Api.payload.dto.PostDto;
import com.blog.Blop_App_Api.payload.Response;
import com.blog.Blop_App_Api.payload.request.PostRequest;
import org.springframework.stereotype.Service;

@Service
public interface PostService {
    PostDto createPost(PostRequest postRequest, Long userId, Long categoryId);
    Response<PostDto> retrievePostsFromUser(Long userId, int pageNo, int pageSize, String sortBy, String sortDir);
    Response<PostDto> retrievePostsFromCategory(Long categoryId, int pageNo, int pageSize, String sortBy, String sortDir);
    PostDto retrieveById(Long id);
    PostDto updatePost(PostRequest postRequest, Long id);
    void deleteById(Long id);
}
