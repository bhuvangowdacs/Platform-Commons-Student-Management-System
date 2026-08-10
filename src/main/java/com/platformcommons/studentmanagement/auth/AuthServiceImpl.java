package com.platformcommons.studentmanagement.auth;

import java.time.LocalDate;

import org.springframework.stereotype.Service;

import com.platformcommons.studentmanagement.entity.Student;
import com.platformcommons.studentmanagement.exception.InvalidCredentialsException;
import com.platformcommons.studentmanagement.repository.StudentRepository;

@Service
public class AuthServiceImpl implements AuthService {

	private final StudentRepository studentRepository;

	public AuthServiceImpl(StudentRepository studentRepository) {
		this.studentRepository = studentRepository;
	}

	@Override
	public LoginResponse adminLogin(LoginRequest request) {
		// TODO Auto-generated method stub
		if ("admin".equals(request.getUsername()) && "admin123".equals(request.getPassword())) {
			return LoginResponse.builder().success(true).message("Admin login successful").build();
		}
		throw new InvalidCredentialsException("Invalid username or password");
	}

	@Override
	public LoginResponse studentLogin(StudentLoginRequest request) {
		// TODO Auto-generated method stub
		Student student = studentRepository.findByStudentCode(request.getStudentCode())
				.orElseThrow(() -> new InvalidCredentialsException("Invalid Student Code"));
		LocalDate dob = LocalDate.parse(request.getDateOfBirth());
		if (!student.getDateOfBirth().equals(dob)) {
			throw new InvalidCredentialsException("Invalid Date Of Birth");
		}
		return LoginResponse.builder().success(true).message("Student login successful").build();
	}

}
