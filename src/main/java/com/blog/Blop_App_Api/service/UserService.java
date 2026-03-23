package com.blog.Blop_App_Api.service;

import com.blog.Blop_App_Api.payload.*;
import com.blog.Blop_App_Api.payload.dto.UserDto;
import com.blog.Blop_App_Api.payload.request.UserRequest;

public interface UserService {
    UserDto createUser(Long roleId, UserRequest userRequest);
    Response<UserDto> retrieveAllUsers(int pageNo, int pageSize, String sortBy, String sortDir);
    UserDto retrieveById(Long userId);
    UserDto updateUser(Long userId, UserRequest userRequest);
    void deleteById(Long userId);
}
