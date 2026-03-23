package com.blog.Blop_App_Api.service;

import com.blog.Blop_App_Api.payload.request.LoginRequest;
import com.blog.Blop_App_Api.payload.request.RegisterRequest;

public interface AuthService {
    String login(LoginRequest loginRequest);
    String register(RegisterRequest request);
}
