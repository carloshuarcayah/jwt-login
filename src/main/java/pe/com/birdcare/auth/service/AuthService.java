package pe.com.birdcare.auth.service;

import pe.com.birdcare.auth.dto.LoginRequest;
import pe.com.birdcare.auth.dto.LoginResponse;
import pe.com.birdcare.auth.dto.RegisterRequest;
import pe.com.birdcare.auth.dto.RegisterResponse;

public interface AuthService {
    LoginResponse login(LoginRequest req);
    RegisterResponse register(RegisterRequest req);
}
