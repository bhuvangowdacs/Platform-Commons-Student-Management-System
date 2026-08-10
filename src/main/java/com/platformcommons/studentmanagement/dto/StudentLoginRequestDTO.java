package com.platformcommons.studentmanagement.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class StudentLoginRequestDTO {

	@NotBlank
	private String studentCode;

	@NotNull
	private LocalDate dateOfBirth;

}
