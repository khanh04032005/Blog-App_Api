package com.blog.Blop_App_Api.service.impl;

import com.blog.Blop_App_Api.entity.Role;
import com.blog.Blop_App_Api.entity.User;
import com.blog.Blop_App_Api.payload.Response;
import com.blog.Blop_App_Api.payload.dto.UserDto;
import com.blog.Blop_App_Api.payload.request.UserRequest;
import com.blog.Blop_App_Api.repository.RoleRepository;
import com.blog.Blop_App_Api.repository.UserRepository;
import com.blog.Blop_App_Api.service.UserService;
import com.blog.Blop_App_Api.utils.EntityFinder;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
@Service
public class UserServiceImpl implements UserService {
    private UserRepository userRepository;
    private RoleRepository roleRepository;
    private ModelMapper mapper;
    private PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, RoleRepository roleRepository,
                           ModelMapper mapper, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.mapper = mapper;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserDto createUser(Long roleId, UserRequest userRequest) {
        Role role = EntityFinder.findRole(roleId, roleRepository);
        User user = mapper.map(userRequest, User.class);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        Set<Role> roles = new HashSet<>();
        roles.add(role);
        user.setRoles(roles);
        User saved = userRepository.save(user);
        UserDto userDto1 = mapper.map(saved, UserDto.class);
        return userDto1;
    }

    @Override
    public Response<UserDto> retrieveAllUsers(int pageNo, int pageSize, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name()) ?
                Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(pageNo, pageSize, sort);
        Page<User> users = userRepository.findAll(pageable);
        List<UserDto> userList = users.getContent().stream().map(
                user -> mapper.map(user, UserDto.class)
        ).toList();
        Response<UserDto> userDtoResponse = new Response<>(
                userList,users.getTotalPages(), pageSize, users.getTotalElements(), users.isLast(), pageNo
        );

        return userDtoResponse;
    }

    @Override
    public UserDto retrieveById(Long userId) {
        User user = EntityFinder.findUser(userId, userRepository);
        UserDto userDto = mapper.map(user, UserDto.class);
        return userDto;
    }

    @Override
    public UserDto updateUser(Long userId, UserRequest userRequest) {
        User user = EntityFinder.findUser(userId, userRepository);
        if(!userRequest.getEmail().isEmpty()) {
            user.setEmail(userRequest.getEmail());
        }
        if(!userRequest.getName().isEmpty()){
            user.setName(userRequest.getName());
        }
        if(!userRequest.getUsername().isEmpty()){
            user.setUsername(userRequest.getUsername());
        }
        if(!userRequest.getPassword().isEmpty()) {
            user.setPassword(passwordEncoder.encode(userRequest.getPassword()));
        }
        User saved  = userRepository.save(user);
        return mapper.map(saved, UserDto.class);
    }

    @Override
    public void deleteById(Long userId) {
        User user = EntityFinder.findUser(userId, userRepository);
        userRepository.delete(user);
    }





}
