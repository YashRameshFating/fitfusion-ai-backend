package com.fitfusion.service;

import com.fitfusion.dto.request.LoginRequest;
import com.fitfusion.dto.request.RegisterRequest;
import com.fitfusion.dto.response.AuthResponse;
import com.fitfusion.dto.response.UserResponse;

public interface AuthService {
   UserResponse register(RegisterRequest request);
   AuthResponse login(LoginRequest request);
}
