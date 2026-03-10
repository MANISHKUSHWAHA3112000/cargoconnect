package com.cargoconnect.auth.common;

public class ApiException extends RuntimeException {
	public ApiException(String message) {
		super(message);
	}
}
