package com.platformcommons.studentmanagement.auth;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	private final AuthService authService;

	public AuthController(AuthService authService) {
		this.authService = authService;
	}

	@PostMapping("/admin/login")
	public ResponseEntity<LoginResponse> adminLogin(@RequestBody LoginRequest request) {
		return ResponseEntity.ok(authService.adminLogin(request));
	}

	@PostMapping("/student/login")
	public ResponseEntity<LoginResponse> studentLogin(@RequestBody StudentLoginRequest request) {
		return ResponseEntity.ok(authService.studentLogin(request));
	}

}
