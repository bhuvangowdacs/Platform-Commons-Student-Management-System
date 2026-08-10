package com.platformcommons.studentmanagement.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.platformcommons.studentmanagement.dto.APIResponse;
import com.platformcommons.studentmanagement.dto.CourseDTO;
import com.platformcommons.studentmanagement.service.CourseService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

	private final CourseService courseService;

	public CourseController(CourseService courseService) {
		this.courseService = courseService;
	}

	@PostMapping
	public ResponseEntity<APIResponse<CourseDTO>> createCourse(@RequestBody CourseDTO dto) {
		CourseDTO response = courseService.createCourse(dto);
		return ResponseEntity.status(HttpStatus.CREATED).body(APIResponse.<CourseDTO>builder().success(true)
				.message("Course created successfully").data(response).build());
	}

	@GetMapping
	public ResponseEntity<APIResponse<List<CourseDTO>>> getAllCourses() {
		List<CourseDTO> response = courseService.getAllCourses();
		return ResponseEntity.ok(APIResponse.<List<CourseDTO>>builder().success(true)
				.message("Courses fetched successfully").data(response).build());
	}

	@GetMapping("/{id}")
	public ResponseEntity<APIResponse<CourseDTO>> getStudent(@PathVariable Long id) {
		CourseDTO response = courseService.getCourseById(id);
		return ResponseEntity.ok(APIResponse.<CourseDTO>builder().success(true).message("Course fetched successfully")
				.data(response).build());
	}

	@PutMapping("/{id}")
	public ResponseEntity<APIResponse<CourseDTO>> updateCourse(@PathVariable Long id,
			@Valid @RequestBody CourseDTO request) {
		CourseDTO response = courseService.updateCourse(id, request);
		return ResponseEntity.ok(APIResponse.<CourseDTO>builder().success(true).message("Course updated successfully")
				.data(response).build());
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<APIResponse<String>> deleteCourse(@PathVariable Long id) {
		courseService.deleteCourse(id);
		return ResponseEntity.ok(
				APIResponse.<String>builder().success(true).message("Course deleted successfully").data(null).build());
	}

	@PostMapping("/{courseId}/students/{studentId}")
	public ResponseEntity<APIResponse<String>> assignCourse(@PathVariable Long courseId, @PathVariable Long studentId) {
		courseService.assignCourse(studentId, courseId);
		return ResponseEntity.ok(
				APIResponse.<String>builder().success(true).message("Course assigned successfully").data(null).build());
	}

	@DeleteMapping("/{courseId}/students/{studentId}")
	public ResponseEntity<APIResponse<String>> removeCourse(@PathVariable Long courseId, @PathVariable Long studentId) {
		courseService.removeCourse(studentId, courseId);
		return ResponseEntity.ok(
				APIResponse.<String>builder().success(true).message("Course removed successfully").data(null).build());
	}

}
