package com.cargoconnect.auth.application.dto;

import com.cargoconnect.auth.domain.RoleType;

public record RegisterRequest(String username,String email, String password,RoleType role) {}

