package com.platformcommons.studentmanagement.dto;

import java.time.LocalDate;
import java.util.List;

import com.platformcommons.studentmanagement.entity.Gender;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StudentRequestDTO {

	@NotBlank(message = "Student code is required")
	private String studentCode;

	@NotBlank(message = "Student name is required")
	private String name;

	@NotNull(message = "Date of birth is required")
	private LocalDate dateOfBirth;

	@NotNull(message = "Gender is required")
	private Gender gender;

	@Email
	private String email;

	private String mobile;

	private String fatherName;

	private String motherName;

	@Valid
	private List<AddressDTO> addresses;

	private List<Long> courseIds;

}
