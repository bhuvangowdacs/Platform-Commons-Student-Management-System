package com.platformcommons.studentmanagement.service;

import com.platformcommons.studentmanagement.dto.AdminLoginRequestDTO;
import com.platformcommons.studentmanagement.dto.StudentLoginRequestDTO;

public interface AuthService {

	String adminLogin(AdminLoginRequestDTO dto);

	String studentLogin(StudentLoginRequestDTO dto);

}
