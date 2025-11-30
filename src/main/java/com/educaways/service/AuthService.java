package com.educaways.service;

import com.educaways.dto.request.LoginRequest;
import com.educaways.dto.request.RefreshTokenRequest;
import com.educaways.dto.request.RegisterRequest;
import com.educaways.dto.response.AuthResponse;
import com.educaways.dto.response.UserResponse;
import com.educaways.exception.BadRequestException;
import com.educaways.exception.UnauthorizedException;
import com.educaways.mapper.UserMapper;
import com.educaways.model.RefreshToken;
import com.educaways.model.User;
import com.educaways.repository.RefreshTokenRepository;
import com.educaways.repository.UserRepository;
import com.educaways.security.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthService {
    
    private final UserRepository userRepository;
    private final RefreshTokenRepository refreshTokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;
    private final AuthenticationManager authenticationManager;
    private final UserMapper userMapper;
    
    @Transactional
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Email already exists");
        }
        
        User user = userMapper.toEntity(request);
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user = userRepository.save(user);
        
        UserDetails userDetails = user;
        String accessToken = jwtTokenProvider.generateToken(userDetails);
        String refreshToken = createRefreshToken(user);
        
        UserResponse userResponse = userMapper.toResponse(user);
        
        return AuthResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .user(userResponse)
                .build();
    }
    
    @Transactional
    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );
        
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new UnauthorizedException("Invalid credentials"));
        
        user.setLastLoginDate(LocalDateTime.now());
        userRepository.save(user);
        
        UserDetails userDetails = user;
        String accessToken = jwtTokenProvider.generateToken(userDetails);
        String refreshToken = createRefreshToken(user);
        
        UserResponse userResponse = userMapper.toResponse(user);
        
        return AuthResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .user(userResponse)
                .build();
    }
    
    @Transactional
    public AuthResponse refreshToken(RefreshTokenRequest request) {
        RefreshToken refreshToken = refreshTokenRepository.findByToken(request.getRefreshToken())
                .orElseThrow(() -> new UnauthorizedException("Invalid refresh token"));
        
        if (refreshToken.getIsRevoked() || refreshToken.getExpiryDate().isBefore(LocalDateTime.now())) {
            throw new UnauthorizedException("Refresh token expired or revoked");
        }
        
        User user = refreshToken.getUser();
        UserDetails userDetails = user;
        String newAccessToken = jwtTokenProvider.generateToken(userDetails);
        String newRefreshToken = createRefreshToken(user);
        
        // Revoke old token
        refreshToken.setIsRevoked(true);
        refreshTokenRepository.save(refreshToken);
        
        UserResponse userResponse = userMapper.toResponse(user);
        
        return AuthResponse.builder()
                .accessToken(newAccessToken)
                .refreshToken(newRefreshToken)
                .user(userResponse)
                .build();
    }
    
    @Transactional
    public void logout(String refreshToken) {
        RefreshToken token = refreshTokenRepository.findByToken(refreshToken)
                .orElse(null);
        
        if (token != null) {
            token.setIsRevoked(true);
            refreshTokenRepository.save(token);
        }
    }
    
    private String createRefreshToken(User user) {
        String token = UUID.randomUUID().toString();
        RefreshToken refreshToken = RefreshToken.builder()
                .user(user)
                .token(token)
                .expiryDate(LocalDateTime.now().plusDays(7))
                .build();
        refreshTokenRepository.save(refreshToken);
        return token;
    }
}

