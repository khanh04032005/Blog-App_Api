package com.blog.Blop_App_Api.service.impl;

import com.blog.Blop_App_Api.entity.Comment;
import com.blog.Blop_App_Api.entity.Post;
import com.blog.Blop_App_Api.payload.dto.CommentDto;
import com.blog.Blop_App_Api.payload.Response;
import com.blog.Blop_App_Api.payload.request.CommentRequest;
import com.blog.Blop_App_Api.repository.CommentRepository;
import com.blog.Blop_App_Api.repository.PostRepository;
import com.blog.Blop_App_Api.service.CommentService;
import com.blog.Blop_App_Api.utils.EntityFinder;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentServiceImpl implements CommentService {

    CommentRepository commentRepository;
    PostRepository postRepository;
    ModelMapper mapper;

    public CommentServiceImpl(CommentRepository commentRepository, ModelMapper mapper, PostRepository postRepository) {
        this.commentRepository = commentRepository;
        this.mapper = mapper;
        this.postRepository = postRepository;
    }

    @Override
    public CommentDto createComment(Long postId, CommentRequest commentRequest) {
        Comment comment = mapper.map(commentRequest, Comment.class);
        Post post = EntityFinder.findPost(postId, postRepository);
        comment.setPost(post);
        Comment saved = commentRepository.save(comment);
        CommentDto commentDto1 = mapper.map(saved, CommentDto.class);

        return commentDto1;
    }

    @Override
    public Response<CommentDto> retrieveAllComments(Long postId, int pageNo, int pageSize, String sortBy, String dir) {
        Sort sort = dir.equalsIgnoreCase(Sort.Direction.ASC.name())
                ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(pageNo, pageSize, sort);
        Post post = EntityFinder.findPost(postId, postRepository);
        Page<Comment> comments = commentRepository.findByPostId(postId, pageable);
        List<Comment> commentList = comments.getContent();
        List<CommentDto> content = commentList.stream().map
                (comment -> mapper.map(comment, CommentDto.class)).toList();
        Response<CommentDto> commentResponse = new Response<>(
                content, comments.getTotalPages(),pageSize, comments.getTotalElements(),
                comments.isLast(), pageNo
        );
        return commentResponse;
    }

    @Override
    public CommentDto retrieveById(Long commentId) {
        Comment comment = EntityFinder.findComment(commentId, commentRepository);
        CommentDto commentDto = mapper.map(comment, CommentDto.class);
        return commentDto;
    }

    @Override
    public CommentDto updateComment(Long commentId, CommentRequest commentRequest) {
        Comment comment = EntityFinder.findComment(commentId, commentRepository);
        if (!commentRequest.getBody().isEmpty()){
            comment.setBody(commentRequest.getBody());
        }
        if (!commentRequest.getEmail().isEmpty()){
            comment.setBody(commentRequest.getEmail());
        }
        if (!commentRequest.getName().isEmpty()) {
            comment.setBody(commentRequest.getName());
        }
        Comment saved = commentRepository.save(comment);
        return mapper.map(saved, CommentDto.class);
    }

    @Override
    public void deleteComment(Long commentId) {
        Comment comment = EntityFinder.findComment(commentId, commentRepository);
        commentRepository.delete(comment);
    }



}
