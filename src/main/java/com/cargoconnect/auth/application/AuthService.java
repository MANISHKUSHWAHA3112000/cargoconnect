package com.cargoconnect.auth.application;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.cargoconnect.auth.application.dto.AuthResponse;
import com.cargoconnect.auth.application.dto.LoginRequest;
import com.cargoconnect.auth.application.dto.RegisterRequest;
import com.cargoconnect.auth.common.ApiException;
import com.cargoconnect.auth.domain.User;
import com.cargoconnect.auth.infrastructure.JpaUserRepository;

@Service
public class AuthService {

	private final JpaUserRepository userRepo;
	private final PasswordEncoder encoder;
	private final JwtService jwtService;
	
	public AuthService(JpaUserRepository userRepo, PasswordEncoder encoder, JwtService jwtService) {
		super();
		this.userRepo = userRepo;
		this.encoder = encoder;
		this.jwtService = jwtService;
	}
	
	public AuthResponse login(LoginRequest request) {
		User user = userRepo.findByUsername(request.username())
				.orElseThrow(()-> new ApiException("User not found"));
		
		if(!encoder.matches(request.password(), user.getPassword())) {
			throw new ApiException("Invalid credentials");
		}
		
		String token = jwtService.generateToken(user);
		String refereshToken = jwtService.generateRefereshToken(user);
		return new AuthResponse(token,refereshToken);
		
		public void register(RegisterRequest request) {
			if(userRepo.existByUsername(request.username())) {
				throw new ApiException("Username already taken");
			}
			
			User user = new User();
			user.setUsername(request.username());
			user.setEmail(request.email());
			user.setPassword(encoder.encode(request.password()));
			user.setRole(request.role);
			userRepo.save(user);
		}
	}
	}
}
