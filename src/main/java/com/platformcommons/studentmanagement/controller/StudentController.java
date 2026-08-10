package com.platformcommons.studentmanagement.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.platformcommons.studentmanagement.dto.APIResponse;
import com.platformcommons.studentmanagement.dto.StudentRequestDTO;
import com.platformcommons.studentmanagement.dto.StudentResponseDTO;
import com.platformcommons.studentmanagement.service.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/students")
@Validated
public class StudentController {

	private final StudentService studentService;

	public StudentController(StudentService studentService) {
		this.studentService = studentService;
	}

	@PostMapping("/create")
	public ResponseEntity<APIResponse<StudentResponseDTO>> createStudent(
			@Valid @RequestBody StudentRequestDTO request) {
		StudentResponseDTO response = studentService.createStudent(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(APIResponse.<StudentResponseDTO>builder().success(true)
				.message("Student created successfully").data(response).build());
	}

	@GetMapping("/{id}")
	public ResponseEntity<APIResponse<StudentResponseDTO>> getStudent(@PathVariable Long id) {
		StudentResponseDTO response = studentService.getStudentById(id);
		return ResponseEntity.ok(APIResponse.<StudentResponseDTO>builder().success(true)
				.message("Student fetched successfully").data(response).build());
	}

	@GetMapping
	public ResponseEntity<APIResponse<List<StudentResponseDTO>>> getAllStudents() {
		List<StudentResponseDTO> response = studentService.getAllStudents();
		return ResponseEntity.ok(APIResponse.<List<StudentResponseDTO>>builder().success(true)
				.message("Students fetched successfully").data(response).build());
	}

	@GetMapping("/search")
	public ResponseEntity<APIResponse<List<StudentResponseDTO>>> searchStudent(@RequestParam String name) {
		List<StudentResponseDTO> response = studentService.searchStudent(name);
		return ResponseEntity.ok(APIResponse.<List<StudentResponseDTO>>builder().success(true)
				.message("Search completed").data(response).build());
	}

	@PutMapping("/{id}")
	public ResponseEntity<APIResponse<StudentResponseDTO>> updateStudent(@PathVariable Long id,
			@Valid @RequestBody StudentRequestDTO request) {
		StudentResponseDTO response = studentService.updateStudent(id, request);
		return ResponseEntity.ok(APIResponse.<StudentResponseDTO>builder().success(true)
				.message("Student updated successfully").data(response).build());
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<APIResponse<String>> deleteStudent(@PathVariable Long id) {
		studentService.deleteStudent(id);
		return ResponseEntity.ok(
				APIResponse.<String>builder().success(true).message("Student deleted successfully").data(null).build());
	}

}
