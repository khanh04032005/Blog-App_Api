package com.blog.Blop_App_Api.service.impl;

import com.blog.Blop_App_Api.payload.Response;
import com.blog.Blop_App_Api.payload.dto.RoleDto;
import com.blog.Blop_App_Api.service.RoleService;

public class RoleServiceImpl implements RoleService {
    @Override
    public RoleDto createUser(Long userId, RoleDto roleDto) {
        return null;
    }

    @Override
    public Response<RoleDto> retrieveAllUsers(int pageNo, int pageSize, String sortBy, String sortDir) {
        return null;
    }

    @Override
    public RoleDto retrieveById(Long roleId) {
        return null;
    }

    @Override
    public RoleDto updateUser(Long userId, RoleDto roleDto) {
        return null;
    }

    @Override
    public void deleteById(Long roleId) {

    }
}
