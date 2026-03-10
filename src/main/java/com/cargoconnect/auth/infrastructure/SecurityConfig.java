package com.cargoconnect.auth.infrastructure;

import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@EnableWebSecurity
public class SecurityConfig {

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http,JwtFilter jwtFilter) throws Exception{
		return http.csrf().disable()
				.authorizeHttpRequest(auth -> auth)
				.requestMatchers("/api/auth/**").permitAll()
				.anyRequest().authenticated())
                .addFilterBefore(jwtFilter ,UsernamePasswordAuthenticationFilter.class)
                .build();
	}
}
