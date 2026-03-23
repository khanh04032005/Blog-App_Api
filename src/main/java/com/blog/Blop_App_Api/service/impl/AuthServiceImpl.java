package com.blog.Blop_App_Api.service.impl;

import com.blog.Blop_App_Api.entity.Role;
import com.blog.Blop_App_Api.entity.User;
import com.blog.Blop_App_Api.exception.BlogApiException;
import com.blog.Blop_App_Api.payload.dto.LoginDto;
import com.blog.Blop_App_Api.payload.request.LoginRequest;
import com.blog.Blop_App_Api.payload.request.RegisterRequest;
import com.blog.Blop_App_Api.repository.RoleRepository;
import com.blog.Blop_App_Api.repository.UserRepository;
import com.blog.Blop_App_Api.security.JwtTokenProvider;
import com.blog.Blop_App_Api.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class AuthServiceImpl implements AuthService {
    private AuthenticationManager authenticationManager;
    private UserRepository userRepository;
    private RoleRepository roleRepository;
    private PasswordEncoder passwordEncoder;
    private JwtTokenProvider jwtTokenProvider;

    public AuthServiceImpl(AuthenticationManager authenticationManager,
                           UserRepository userRepository,
                           RoleRepository roleRepository,
                           PasswordEncoder passwordEncoder,
                           JwtTokenProvider jwtTokenProvider) {
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtTokenProvider = jwtTokenProvider;
    }

    @Override
    public String login(LoginRequest loginRequest) {
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                loginRequest.getUsernameOrEmail(), loginRequest.getPassword()
        ));
        SecurityContextHolder.getContext().setAuthentication(authentication);
        String token = jwtTokenProvider.generateToken(authentication);
        return token;
    }

    @Override
    public String register(RegisterRequest request) {
        if(userRepository.existsByUsername(request.getUsername())) {
            throw new BlogApiException("Username is already exist", HttpStatus.BAD_REQUEST);
        }

        if(userRepository.existsByEmail(request.getEmail())) {
            throw new BlogApiException("Email is already exist", HttpStatus.BAD_REQUEST);
        }

        User user = new User();
        user.setName(request.getName());
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        Set<Role> roleSet = new HashSet<>();
        Role userRole = roleRepository.findByName("ROLE_USER").get();
        roleSet.add(userRole);
        user.setRoles(roleSet);
        userRepository.save(user);

        return "User registered successfully";
    }

}



























