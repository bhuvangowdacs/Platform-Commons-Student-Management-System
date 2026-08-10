package com.platformcommons.studentmanagement.mapper;

import java.util.stream.Collectors;

import com.platformcommons.studentmanagement.dto.StudentRequestDTO;
import com.platformcommons.studentmanagement.dto.StudentResponseDTO;
import com.platformcommons.studentmanagement.entity.Student;

public class StudentMapper {

	public StudentMapper() {
		// TODO Auto-generated constructor stub
	}

	public static StudentResponseDTO toDTO(Student student) {

		if (student == null) {
			return null;
		}

		return StudentResponseDTO.builder().id(student.getId()).studentCode(student.getStudentCode())
				.name(student.getName()).dateOfBirth(student.getDateOfBirth()).gender(student.getGender())
				.email(student.getEmail()).mobile(student.getMobile()).fatherName(student.getFatherName())
				.motherName(student.getMotherName())
				.addresses(student.getAddresses().stream().map(AddressMapper::toDTO).collect(Collectors.toList()))
				.courses(student.getCourses().stream().map(CourseMapper::toDTO).collect(Collectors.toList())).build();
	}

	public static Student toEntity(StudentRequestDTO dto) {

		if (dto == null) {
			return null;
		}

		return Student.builder().studentCode(dto.getStudentCode()).name(dto.getName()).dateOfBirth(dto.getDateOfBirth())
				.gender(dto.getGender()).email(dto.getEmail()).mobile(dto.getMobile()).fatherName(dto.getFatherName())
				.motherName(dto.getMotherName()).build();
	}

}
