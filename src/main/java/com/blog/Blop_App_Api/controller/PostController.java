package com.blog.Blop_App_Api.controller;

import com.blog.Blop_App_Api.payload.dto.PostDto;
import com.blog.Blop_App_Api.payload.Response;
import com.blog.Blop_App_Api.payload.request.PostRequest;
import com.blog.Blop_App_Api.service.PostService;
import com.blog.Blop_App_Api.utils.AppConstraints;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/api/posts")
public class PostController {
    private PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @PostMapping("/users/{userId}/categories/{categoryId}")
    public ResponseEntity<PostDto> createPost(@Valid @RequestBody PostRequest postRequest,
                                              @PathVariable Long userId,
                                              @PathVariable Long categoryId) {
        PostDto saved = postService.createPost(postRequest, userId, categoryId);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(saved.getId()).toUri();
        return ResponseEntity.created(location).body(saved);
    }

    @GetMapping("/users/{userId}")
    public ResponseEntity<Response<PostDto>> retrievePostsFromUser
            (@PathVariable Long userId,
             @RequestParam(value = "pageNo", defaultValue = AppConstraints.DEFAULT_PAGE_NUMBER, required = false) int pageNo,
             @RequestParam(value = "pageSize", defaultValue = AppConstraints.DEFAULT_PAGE_SIZE, required = false) int pageSize,
             @RequestParam(value = "sortBy", defaultValue = AppConstraints.DEFAULT_SORT_BY, required = false) String sortBy,
             @RequestParam(value = "sortDir", defaultValue = AppConstraints.DEFAULT_SORT_DIR, required = false) String sortDir
             ) {
        Response<PostDto> postResponse = postService.retrievePostsFromUser(userId, pageNo, pageSize, sortBy, sortDir);
        return ResponseEntity.ok().body(postResponse);
    }

    @GetMapping("/categories/{categoryId}")
    public ResponseEntity<Response<PostDto>> retrievePostsFromCategory
            (@PathVariable Long categoryId,
             @RequestParam(value = "pageNo", defaultValue = AppConstraints.DEFAULT_PAGE_NUMBER, required = false) int pageNo,
             @RequestParam(value = "pageSize", defaultValue = AppConstraints.DEFAULT_PAGE_SIZE, required = false) int pageSize,
             @RequestParam(value = "sortBy", defaultValue = AppConstraints.DEFAULT_SORT_BY, required = false) String sortBy,
             @RequestParam(value = "sortDir", defaultValue = AppConstraints.DEFAULT_SORT_DIR, required = false) String sortDir
            ) {
        Response<PostDto> postResponse = postService.retrievePostsFromCategory(categoryId, pageNo, pageSize, sortBy, sortDir);
        return ResponseEntity.ok().body(postResponse);
    }

    @GetMapping("/{id}")
    public PostDto retrieveById(@PathVariable Long id) {
        return postService.retrieveById(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PostDto> updatePost(@Valid @RequestBody PostRequest postRequest, @PathVariable Long id) {
        PostDto updated = postService.updatePost(postRequest, id);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().build().toUri();
        return ResponseEntity.ok().location(location).body(updated);
    }

    @DeleteMapping("/{id}")
    public void deletePost(@PathVariable Long id) {
        postService.deleteById(id);
    }
}
