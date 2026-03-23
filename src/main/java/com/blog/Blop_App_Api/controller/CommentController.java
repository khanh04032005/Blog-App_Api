package com.blog.Blop_App_Api.controller;

import com.blog.Blop_App_Api.payload.dto.CommentDto;
import com.blog.Blop_App_Api.payload.Response;
import com.blog.Blop_App_Api.payload.request.CommentRequest;
import com.blog.Blop_App_Api.service.CommentService;
import com.blog.Blop_App_Api.utils.AppConstraints;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
public class CommentController {
    private CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @PostMapping("/api/posts/{postId}/comments")
    public ResponseEntity<CommentDto> createComment(@PathVariable Long postId,  @Valid @RequestBody CommentRequest commentRequest) {
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(commentRequest.getId()).toUri();
        CommentDto saved = commentService.createComment(postId,commentRequest);
        return ResponseEntity.created(location).body(saved);
    }

    @GetMapping("/api/posts/{postId}/comments")
    public ResponseEntity<Response<CommentDto>> retrievesAllComments(
            @PathVariable Long postId,
            @RequestParam(value = "pageNo", defaultValue = AppConstraints.DEFAULT_PAGE_NUMBER, required = false) int pageNo,
            @RequestParam(value = "pageSize", defaultValue = AppConstraints.DEFAULT_PAGE_SIZE, required = false) int pageSize,
            @RequestParam(value = "sortBy", defaultValue = AppConstraints.DEFAULT_SORT_BY, required = false) String sortBy,
            @RequestParam(value = "sortDir", defaultValue = AppConstraints.DEFAULT_SORT_DIR, required = false) String sortDir
    ) {
        Response<CommentDto> commentResponse = commentService.retrieveAllComments(postId, pageNo, pageSize, sortBy, sortDir);
        return ResponseEntity.ok().body(commentResponse);
    }

    @GetMapping("/api/comments/{id}")
    public ResponseEntity<CommentDto> retrieveById(@PathVariable Long id) {
        CommentDto commentDto = commentService.retrieveById(id);
        return ResponseEntity.ok().body(commentDto);
    }

    @PutMapping("/api/comments/{id}")
    public ResponseEntity<CommentDto> updateComments(@PathVariable Long id,
                                                     @Valid @RequestBody CommentRequest commentRequest) {
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().build().toUri();
        CommentDto updated = commentService.updateComment(id, commentRequest);
        return ResponseEntity.ok().location(location).body(updated);
    }

    @DeleteMapping("/api/comments/{id}")
    public void deleteById(@PathVariable Long id) {
        commentService.deleteComment(id);
    }


}
