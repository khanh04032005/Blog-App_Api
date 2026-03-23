package com.blog.Blop_App_Api.service;

import com.blog.Blop_App_Api.payload.dto.CommentDto;
import com.blog.Blop_App_Api.payload.Response;
import com.blog.Blop_App_Api.payload.request.CommentRequest;

public interface CommentService {
    CommentDto createComment(Long postId, CommentRequest commentRequest);
    Response<CommentDto> retrieveAllComments(Long postId, int pageNo, int pageSize, String sortBy, String dir);
    CommentDto retrieveById( Long commentId);
    CommentDto updateComment(Long CommentId, CommentRequest commentRequest);
    void deleteComment(Long commentId);

}
