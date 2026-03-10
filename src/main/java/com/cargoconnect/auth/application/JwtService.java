package com.cargoconnect.auth.application;

import java.util.Date;

import org.springframework.stereotype.Service;

import com.cargoconnect.auth.domain.User;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

@Service
public class JwtService {

	
	private final String secret = "mySecretKey";
	
	public String generateToken(User user) {
		return Jwts.builder()
				.setSubject(user.getUsername())
				.claim("role", user.getRole().name())
				.setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis()+1000*60*15))  // 15 min
				.signWith(SignatureAlgorithm.HS256,secret)
				.compact();
				
	}
	
	public String generateRefereshToken(User user) {
		return Jwts.builder()
				.setSubject(user.getUsername())
				.setExpiration(new Date(System.currentTimeMillis()+1000*60*60))
				.signWith(SignatureAlgorithm.HS256,secret)
				.compact();
	}
	public Claims validateToken(String token) {
		return Jwts.parser().setSigningKey(secret).parseClaimsJws(token).getBody();
	}
}