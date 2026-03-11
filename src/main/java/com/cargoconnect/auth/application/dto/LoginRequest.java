package com.cargoconnect.auth.application.dto;

import com.cargoconnect.auth.domain.RoleType;

public record LoginRequest(String username,String password) {}
