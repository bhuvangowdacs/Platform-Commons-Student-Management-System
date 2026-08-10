package com.platformcommons.studentmanagement.auth;

import lombok.Data;

@Data
public class StudentLoginRequest {

	private String studentCode;
	private String dateOfBirth;

}
