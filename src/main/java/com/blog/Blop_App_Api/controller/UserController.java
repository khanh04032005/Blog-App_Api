package com.blog.Blop_App_Api.controller;

import com.blog.Blop_App_Api.payload.Response;
import com.blog.Blop_App_Api.payload.dto.UserDto;
import com.blog.Blop_App_Api.payload.request.UserRequest;
import com.blog.Blop_App_Api.service.UserService;
import com.blog.Blop_App_Api.utils.AppConstraints;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/{roleId}")
    @PreAuthorize("hasRole(ADMIN)")
    public ResponseEntity<UserDto> createUser(@Valid @RequestBody UserRequest userRequest,
                                              @PathVariable Long roleId) {
        UserDto userDto = userService.createUser(roleId, userRequest);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .replacePath("/api/users/{id}")
                .buildAndExpand(userDto.getId()).toUri();
        return ResponseEntity.created(location).body(userDto);
    }

    @GetMapping
    public ResponseEntity<Response<UserDto>> retrieveAllUsers(
            @RequestParam(value = "pageNo", defaultValue = AppConstraints.DEFAULT_PAGE_NUMBER, required = false) int pageNo,
            @RequestParam(value = "pageSize", defaultValue = AppConstraints.DEFAULT_PAGE_SIZE, required = false) int pageSize,
            @RequestParam(value = "sortBy", defaultValue = AppConstraints.DEFAULT_SORT_BY, required = false) String sortBy,
            @RequestParam(value = "sortDir", defaultValue = AppConstraints.DEFAULT_SORT_DIR, required = false) String sortDir

    ) {
        Response<UserDto> userDtoResponse = userService.retrieveAllUsers(pageNo, pageSize, sortBy, sortDir);
        return ResponseEntity.ok().body(userDtoResponse);
    }

    @GetMapping("/{userId}")
    public UserDto retrieveById(@PathVariable Long userId) {
        return userService.retrieveById(userId);
    }

    @PutMapping("/{userId}")
    public ResponseEntity<UserDto> updateUser(@PathVariable Long userId,
                                              @Valid @RequestBody UserRequest userRequest) {
        UserDto userDto = userService.updateUser(userId, userRequest);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().build().toUri();
        return ResponseEntity.ok().location(location).body(userDto);
    }

    @DeleteMapping("/{userId}")
    @PreAuthorize("hasRole(ADMIN)")
    public void deleteUser (Long userId) {
        userService.deleteById(userId);
    }
}
