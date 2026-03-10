package com.cargoconnect.auth.infrastructure;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import com.cargoconnect.auth.application.JwtService;


import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.AssertFalse.List;

public class JwtFilter extends OncePerRequestFilter {
	
	private final JwtService jwtService;

	public JwtFilter(JwtService jwtService) {
		this.jwtService=jwtService;	
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		
		String header = request.getHeader("Authorization");
		if(header!=null && header.startsWith("Bearer")){
			String token =header.substring(7);
			Claims claims =jwtService.validateToken(token);
			String username=claims.getSubject();
			String role = claims.get("role",String.class);
			
			UsernamePasswordAuthenticationToken auth=
					new UsernamePasswordAuthenticationToken(username, null,List.of(new SimpleGrantedAuthority("ROLE_"+ role)));
			
			SecurityContextHolder.getContext().setAuthentication(auth);
			
		}
		
		filterChain.doFilter(request,response);
		
	}

}
