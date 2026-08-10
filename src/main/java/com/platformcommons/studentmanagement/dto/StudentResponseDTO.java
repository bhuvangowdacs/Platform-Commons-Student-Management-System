package com.platformcommons.studentmanagement.dto;

import java.time.LocalDate;
import java.util.List;

import com.platformcommons.studentmanagement.entity.Gender;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StudentResponseDTO {

	private Long id;

	private String studentCode;

	private String name;

	private LocalDate dateOfBirth;

	private Gender gender;

	private String email;

	private String mobile;

	private String fatherName;

	private String motherName;

	private List<AddressDTO> addresses;

	private List<CourseDTO> courses;

}
