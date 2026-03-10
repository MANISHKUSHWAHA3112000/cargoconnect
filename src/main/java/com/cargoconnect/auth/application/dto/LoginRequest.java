package com.cargoconnect.auth.application.dto;

import com.cargoconnect.auth.domain.RoleType;

public record LoginRequest(String username,String password) {}
public record RegisterRequest(String username,String email, String password,RoleType role) {}
public record AuthResponse(String token,String refereshToken) {}
