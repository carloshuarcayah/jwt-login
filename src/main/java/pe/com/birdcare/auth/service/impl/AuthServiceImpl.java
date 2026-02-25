package pe.com.birdcare.auth.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import pe.com.birdcare.auth.dto.LoginRequest;
import pe.com.birdcare.auth.dto.LoginResponse;
import pe.com.birdcare.auth.dto.RegisterRequest;
import pe.com.birdcare.auth.dto.RegisterResponse;
import pe.com.birdcare.auth.entity.User;
import pe.com.birdcare.auth.enums.Rol;
import pe.com.birdcare.auth.repository.UserRepository;
import pe.com.birdcare.auth.security.JwtUtil;
import pe.com.birdcare.auth.service.AuthService;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    //LUEGO IMPLEMENTO MAPPERS, MAÑANA

    @Override
    public RegisterResponse register(RegisterRequest req) {
        User user = User
                .builder()
                .username(req.username())
                .email(req.email())
                .password(passwordEncoder.encode(req.password()))
                .rol(Rol.USER)
                .build();

        userRepository.save(user);

        return new RegisterResponse("Your account has been created",user.getUsername());
    }

    @Override
    public LoginResponse login(LoginRequest req) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(req.username(),req.password()));

        User user = userRepository.findByUsername(req.username()).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        String token = jwtUtil.generateToken(user.getUsername());

        return new LoginResponse(token, user.getUsername(), user.getRol().name());
    }
}
