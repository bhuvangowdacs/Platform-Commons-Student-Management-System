package com.platformcommons.studentmanagement.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.platformcommons.studentmanagement.dto.CourseDTO;
import com.platformcommons.studentmanagement.entity.Course;
import com.platformcommons.studentmanagement.entity.Student;
import com.platformcommons.studentmanagement.exception.DuplicateResourceException;
import com.platformcommons.studentmanagement.exception.ResourceNotFoundException;
import com.platformcommons.studentmanagement.mapper.CourseMapper;
import com.platformcommons.studentmanagement.repository.CourseRepository;
import com.platformcommons.studentmanagement.repository.StudentRepository;

@Service
@Transactional
public class CourseServiceImpl implements CourseService {

	private final CourseRepository courseRepository;
	private final StudentRepository studentRepository;

	public CourseServiceImpl(CourseRepository courseRepository, StudentRepository studentRepository) {
		this.courseRepository = courseRepository;
		this.studentRepository = studentRepository;
	}

	@Override
	public CourseDTO createCourse(CourseDTO dto) {
		// TODO Auto-generated method stub
		validateCourse(dto);
		Course course = Course.builder().courseName(dto.getCourseName()).description(dto.getDescription())
				.courseType(dto.getCourseType()).duration(dto.getDuration()).topics(dto.getTopics()).build();
		Course savedCourse = courseRepository.save(course);
		return CourseMapper.toDTO(savedCourse);
	}

	private void validateCourse(CourseDTO dto) {
		// TODO Auto-generated method stub
		if (courseRepository.existsByCourseName(dto.getCourseName())) {
			throw new DuplicateResourceException("Course already exists with name : " + dto.getCourseName());
		}
	}

	@Override
	public CourseDTO updateCourse(Long id, CourseDTO dto) {
		// TODO Auto-generated method stub
		Course course = courseRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Course not found with id : " + id));
		course.setCourseName(dto.getCourseName());
		course.setDescription(dto.getDescription());
		course.setCourseType(dto.getCourseType());
		course.setDuration(dto.getDuration());
		course.setTopics(dto.getTopics());
		Course updatedCourse = courseRepository.save(course);
		return CourseMapper.toDTO(updatedCourse);
	}

	@Override
	@Transactional(readOnly = true)
	public CourseDTO getCourseById(Long id) {
		// TODO Auto-generated method stub
		Course course = courseRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Course not found with id : " + id));
		return CourseMapper.toDTO(course);
	}

	@Override
	@Transactional(readOnly = true)
	public List<CourseDTO> getAllCourses() {
		// TODO Auto-generated method stub
		return courseRepository.findAll().stream().map(CourseMapper::toDTO).toList();
	}

	@Override
	public void deleteCourse(Long id) {
		// TODO Auto-generated method stub
		Course course = courseRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Course not found with id : " + id));
		courseRepository.delete(course);
	}

	@Override
	public void assignCourse(Long studentId, Long courseId) {
		// TODO Auto-generated method stub
		Student student = studentRepository.findById(studentId)
				.orElseThrow(() -> new ResourceNotFoundException("Student not found with id : " + studentId));
		Course course = courseRepository.findById(courseId)
				.orElseThrow(() -> new ResourceNotFoundException("Course not found with id : " + courseId));
		student.getCourses().add(course);
		studentRepository.save(student);
	}

	@Override
	public void removeCourse(Long studentId, Long courseId) {
		// TODO Auto-generated method stub
		Student student = studentRepository.findById(studentId)
				.orElseThrow(() -> new ResourceNotFoundException("Student not found with id : " + studentId));
		Course course = courseRepository.findById(courseId)
				.orElseThrow(() -> new ResourceNotFoundException("Course not found with id : " + courseId));
		student.getCourses().remove(course);
		studentRepository.save(student);
	}

}
