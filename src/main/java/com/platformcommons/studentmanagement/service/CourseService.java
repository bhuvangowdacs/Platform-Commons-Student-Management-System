package com.platformcommons.studentmanagement.service;

import java.util.List;

import com.platformcommons.studentmanagement.dto.CourseDTO;

public interface CourseService {

	CourseDTO createCourse(CourseDTO dto);

	CourseDTO updateCourse(Long id, CourseDTO dto);

	CourseDTO getCourseById(Long id);

	List<CourseDTO> getAllCourses();

	void deleteCourse(Long id);

	void assignCourse(Long studentId, Long courseId);

	void removeCourse(Long studentId, Long courseId);
}
