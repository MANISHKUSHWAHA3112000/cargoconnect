package com.cargoconnect.auth.infrastructure;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cargoconnect.auth.domain.User;

public interface JpaUserRepository  extends JpaRepository<User, Long>{
	Optional<User>findByUsername(String username);
	boolean existByUsername(String username);

}
