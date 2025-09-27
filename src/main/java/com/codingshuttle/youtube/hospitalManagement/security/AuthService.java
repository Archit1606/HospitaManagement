package com.codingshuttle.youtube.hospitalManagement.security;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.codingshuttle.youtube.hospitalManagement.dto.LoginRequestDto;
import com.codingshuttle.youtube.hospitalManagement.dto.LoginResponseDto;
import com.codingshuttle.youtube.hospitalManagement.dto.SignupResponseDto;
import com.codingshuttle.youtube.hospitalManagement.entity.User;
import com.codingshuttle.youtube.hospitalManagement.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final AuthUtil authUtil;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder; // Add this bean in your SecurityConfig

    public AuthService(AuthenticationManager authenticationManager, AuthUtil authUtil, UserRepository userRepository,
			PasswordEncoder passwordEncoder) {
		super();
		this.authenticationManager = authenticationManager;
		this.authUtil = authUtil;
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}

	// LOGIN
    public LoginResponseDto login(LoginRequestDto loginRequestDto) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequestDto.getUsername(),
                        loginRequestDto.getPassword()
                )
        );

        User user = (User) authentication.getPrincipal();
        String token = authUtil.generateAccessToken(user);
        return new LoginResponseDto(token, user.getId());
    }

    // SIGNUP
    public SignupResponseDto signup(LoginRequestDto signupRequestDto) {
        userRepository.findByUsername(signupRequestDto.getUsername())
                .ifPresent(u -> { throw new IllegalArgumentException("User already exists"); });

        // Hash the password before saving
        User user = new User();
        user.setUsername(signupRequestDto.getUsername());
        user.setPassword(passwordEncoder.encode(signupRequestDto.getPassword())); // encode the password
        userRepository.save(user);

   

        return new SignupResponseDto(user.getId(), user.getUsername());
    }
}
