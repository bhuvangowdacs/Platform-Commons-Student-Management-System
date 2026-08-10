package com.platformcommons.studentmanagement.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.platformcommons.studentmanagement.dto.StudentResponseDTO;
import com.platformcommons.studentmanagement.entity.Gender;
import com.platformcommons.studentmanagement.entity.Student;
import com.platformcommons.studentmanagement.repository.AddressRepository;
import com.platformcommons.studentmanagement.repository.CourseRepository;
import com.platformcommons.studentmanagement.repository.StudentRepository;

@ExtendWith(MockitoExtension.class)
public class StudentServiceImplTest {

	@Mock
	private StudentRepository studentRepository;

	@Mock
	private CourseRepository courseRepository;

	@Mock
	private AddressRepository addressRepository;

	@InjectMocks
	private StudentServiceImpl studentService;

	@Test
	void shouldReturnStudent_WhenStudentExists() {

		Student student = Student.builder().id(1L).studentCode("STU001").name("Bhuvan C S")
				.dateOfBirth(LocalDate.of(1997, 4, 28)).gender(Gender.MALE).email("bbhuvangowda@gmail.com")
				.mobile("9008570558").fatherName("Father").motherName("Mother").build();

		when(studentRepository.findById(1L)).thenReturn(Optional.of(student));

		StudentResponseDTO response = studentService.getStudentById(1L);

		assertNotNull(response);
		assertEquals("STU001", response.getStudentCode());
		assertEquals("Bhuvan", response.getName());
	}

}
