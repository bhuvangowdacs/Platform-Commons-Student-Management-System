package com.platformcommons.studentmanagement.service;

import java.util.List;

import com.platformcommons.studentmanagement.dto.StudentRequestDTO;
import com.platformcommons.studentmanagement.dto.StudentResponseDTO;

public interface StudentService {

	StudentResponseDTO createStudent(StudentRequestDTO request);

	StudentResponseDTO updateStudent(Long id, StudentRequestDTO request);

	StudentResponseDTO getStudentById(Long id);

	List<StudentResponseDTO> getAllStudents();

	List<StudentResponseDTO> searchStudent(String name);

	void deleteStudent(Long id);

}
