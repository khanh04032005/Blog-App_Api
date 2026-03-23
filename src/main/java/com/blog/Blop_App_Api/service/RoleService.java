package com.blog.Blop_App_Api.service;

import com.blog.Blop_App_Api.payload.Response;
import com.blog.Blop_App_Api.payload.dto.RoleDto;

public interface RoleService {
    RoleDto createUser(Long userId, RoleDto roleDto);
    Response<RoleDto> retrieveAllUsers(int pageNo, int pageSize, String sortBy, String sortDir);
    RoleDto retrieveById(Long roleId);
    RoleDto updateUser(Long userId, RoleDto roleDto);
    void deleteById(Long roleId);
}
