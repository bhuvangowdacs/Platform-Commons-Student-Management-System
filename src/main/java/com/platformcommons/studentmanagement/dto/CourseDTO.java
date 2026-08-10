package com.platformcommons.studentmanagement.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CourseDTO {

	private Long id;

	@NotBlank(message = "Course name is required")
	private String courseName;

	private String description;

	@NotBlank(message = "Course type is required")
	private String courseType;

	@NotNull(message = "Duration is required")
	private Integer duration;

	private String topics;

}
