package com.blog.Blop_App_Api.service.impl;

import com.blog.Blop_App_Api.entity.Category;
import com.blog.Blop_App_Api.entity.Post;
import com.blog.Blop_App_Api.entity.User;
import com.blog.Blop_App_Api.payload.dto.PostDto;
import com.blog.Blop_App_Api.payload.Response;
import com.blog.Blop_App_Api.payload.request.PostRequest;
import com.blog.Blop_App_Api.repository.CategoryRepository;
import com.blog.Blop_App_Api.repository.PostRepository;
import com.blog.Blop_App_Api.repository.UserRepository;
import com.blog.Blop_App_Api.service.PostService;
import com.blog.Blop_App_Api.utils.EntityFinder;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.PageRequest;

import java.util.List;

@Service
public class PostServiceImpl implements PostService {

    private ModelMapper mapper;
    private PostRepository postRepository;
    private UserRepository userRepository;
    private CategoryRepository categoryRepository;

    public PostServiceImpl(ModelMapper mapper, PostRepository postRepository,
                           UserRepository userRepository,
                           CategoryRepository categoryRepository) {
        this.mapper = mapper;
        this.postRepository = postRepository;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public PostDto createPost(PostRequest postRequest, Long userId, Long categoryId) {
        Post post = mapper.map(postRequest, Post.class);
        User user = EntityFinder.findUser(userId, userRepository);
        post.setUser(user);
        Category category = EntityFinder.findCategory(categoryId, categoryRepository);
        post.setCategory(category);
        post = postRepository.save(post);
        PostDto postDto1 = mapper.map(post, PostDto.class);
        return postDto1;
    }

    @Override
    public Response<PostDto> retrievePostsFromUser(Long userId, int pageNo, int pageSize, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name())
                ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(pageNo, pageSize, sort);
        Page<Post> posts = postRepository.findByUserId(userId, pageable);
        List<Post> post = posts.getContent();
        List<PostDto> content = post.stream()
                .map(post1 -> mapper.map(post1, PostDto.class))
                .toList();
        Response<PostDto> postResponse = new Response<>();
        postResponse.setContents(content);
        postResponse.setLast(posts.isLast());
        postResponse.setPageNo(posts.getNumber());
        postResponse.setPageSize(posts.getSize());
        postResponse.setTotalElements(posts.getTotalElements());
        postResponse.setTotalPages(posts.getTotalPages());

        return postResponse;

    }

    @Override
    public Response<PostDto> retrievePostsFromCategory(Long categoryId, int pageNo, int pageSize, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name())
                ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(pageNo, pageSize, sort);
        Page<Post> posts = postRepository.findByCategoryId(categoryId, pageable);
        List<Post> post = posts.getContent();
        List<PostDto> content = post.stream()
                .map(post1 -> mapper.map(post1, PostDto.class))
                .toList();
        Response<PostDto> postResponse = new Response<>();
        postResponse.setContents(content);
        postResponse.setLast(posts.isLast());
        postResponse.setPageNo(posts.getNumber());
        postResponse.setPageSize(posts.getSize());
        postResponse.setTotalElements(posts.getTotalElements());
        postResponse.setTotalPages(posts.getTotalPages());

        return postResponse;

    }

    @Override
    public PostDto retrieveById(Long postId) {
        Post post = EntityFinder.findPost(postId, postRepository);
        PostDto postDto = mapper.map(post, PostDto.class);
        return postDto;
    }

    @Override
    public PostDto updatePost(PostRequest postRequest, Long postId) {
        Post post = EntityFinder.findPost(postId, postRepository);
        Category category = EntityFinder.findCategory(postRequest.getCategoryId(), categoryRepository);
        post.setCategory(category);
        if(!postRequest.getContent().isEmpty()) {
            post.setContent(postRequest.getContent());
        }
        if(!postRequest.getDescription().isEmpty()) {
            post.setDescription(postRequest.getDescription());
        }
        if(!postRequest.getTitle().isEmpty()) {
            post.setTitle(postRequest.getTitle());
        }
        post = postRepository.save(post);
        PostDto postDto1 = mapper.map(post, PostDto.class);
        return postDto1;
    }

    @Override
    public void deleteById(Long postId) {
        Post post = EntityFinder.findPost(postId, postRepository);
        postRepository.delete(post);
    }


}
