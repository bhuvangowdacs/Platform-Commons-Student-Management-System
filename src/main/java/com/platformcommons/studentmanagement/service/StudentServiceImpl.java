package com.platformcommons.studentmanagement.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.platformcommons.studentmanagement.dto.StudentRequestDTO;
import com.platformcommons.studentmanagement.dto.StudentResponseDTO;
import com.platformcommons.studentmanagement.entity.Address;
import com.platformcommons.studentmanagement.entity.Course;
import com.platformcommons.studentmanagement.entity.Student;
import com.platformcommons.studentmanagement.exception.DuplicateResourceException;
import com.platformcommons.studentmanagement.exception.ResourceNotFoundException;
import com.platformcommons.studentmanagement.mapper.AddressMapper;
import com.platformcommons.studentmanagement.mapper.StudentMapper;
import com.platformcommons.studentmanagement.repository.AddressRepository;
import com.platformcommons.studentmanagement.repository.CourseRepository;
import com.platformcommons.studentmanagement.repository.StudentRepository;

import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class StudentServiceImpl implements StudentService {

	private final StudentRepository studentRepository;
	private final CourseRepository courseRepository;
	private final AddressRepository addressRepository;

	public StudentServiceImpl(StudentRepository studentRepository, CourseRepository courseRepository,
			AddressRepository addressRepository) {
		this.studentRepository = studentRepository;
		this.courseRepository = courseRepository;
		this.addressRepository = addressRepository;
	}

	@Override
	public StudentResponseDTO createStudent(StudentRequestDTO request) {
		// TODO Auto-generated method stub
		validateStudent(request);
		Student student = StudentMapper.toEntity(request);
		mapAddresses(student, request);
		assignCourses(student, request);
		Student savedStudent = studentRepository.save(student);
		return StudentMapper.toDTO(savedStudent);
	}

	private void validateStudent(StudentRequestDTO request) {
		// TODO Auto-generated method stub
		if (studentRepository.existsByStudentCode(request.getStudentCode())) {
			throw new DuplicateResourceException("Student Code already exists");
		}

		if (request.getEmail() != null && studentRepository.existsByEmail(request.getEmail())) {
			throw new DuplicateResourceException("Email already exists");
		}
	}

	private void mapAddresses(Student student, StudentRequestDTO request) {
		// TODO Auto-generated method stub
		if (request.getAddresses() == null) {
			return;
		}
		request.getAddresses().forEach(addressDTO -> {
			Address address = AddressMapper.toEntity(addressDTO);
			address.setStudent(student);
			student.getAddresses().add(address);
		});
	}

	private void assignCourses(Student student, StudentRequestDTO request) {
		// TODO Auto-generated method stub
		if (request.getCourseIds() == null) {
			return;
		}
		request.getCourseIds().forEach(courseId -> {
			Course course = courseRepository.findById(courseId)
					.orElseThrow(() -> new ResourceNotFoundException("Course not found : " + courseId));
			student.getCourses().add(course);
		});
	}

	@Override
	public StudentResponseDTO updateStudent(Long id, StudentRequestDTO request) {
		// TODO Auto-generated method stub
		Student student = studentRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Student not found with id : " + id));
		updateBasicDetails(student, request);
		updateAddresses(student, request);
		updateCourses(student, request);
		Student updatedStudent = studentRepository.save(student);
		return StudentMapper.toDTO(updatedStudent);
	}

	private void updateBasicDetails(Student student, StudentRequestDTO request) {
		// TODO Auto-generated method stub
		student.setName(request.getName());
		student.setDateOfBirth(request.getDateOfBirth());
		student.setGender(request.getGender());
		student.setEmail(request.getEmail());
		student.setMobile(request.getMobile());
		student.setFatherName(request.getFatherName());
		student.setMotherName(request.getMotherName());
	}

	private void updateAddresses(Student student, StudentRequestDTO request) {
		// TODO Auto-generated method stub
		student.getAddresses().clear();
		mapAddresses(student, request);
	}

	private void updateCourses(Student student, StudentRequestDTO request) {
		// TODO Auto-generated method stub
		student.getCourses().clear();
		assignCourses(student, request);
	}

	@Override
	@Transactional(readOnly = true)
	public StudentResponseDTO getStudentById(Long id) {
		// TODO Auto-generated method stub
		Student student = studentRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Student not found with id : " + id));
		return StudentMapper.toDTO(student);
	}

	@Override
	@Transactional(readOnly = true)
	public List<StudentResponseDTO> getAllStudents() {
		// TODO Auto-generated method stub
		return studentRepository.findAll().stream().map(StudentMapper::toDTO).toList();
	}

	@Override
	@Transactional(readOnly = true)
	public List<StudentResponseDTO> searchStudent(String name) {
		// TODO Auto-generated method stub
		return studentRepository.findByNameContainingIgnoreCase(name).stream().map(StudentMapper::toDTO).toList();
	}

	@Override
	public void deleteStudent(Long id) {
		// TODO Auto-generated method stub
		Student student = studentRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Student not found with id : " + id));
		studentRepository.delete(student);
	}

}
