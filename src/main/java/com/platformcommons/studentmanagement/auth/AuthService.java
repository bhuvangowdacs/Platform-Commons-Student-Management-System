package com.platformcommons.studentmanagement.auth;

public interface AuthService {

	LoginResponse adminLogin(LoginRequest request);

	LoginResponse studentLogin(StudentLoginRequest request);

}
