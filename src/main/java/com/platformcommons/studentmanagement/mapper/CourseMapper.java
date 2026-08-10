package com.platformcommons.studentmanagement.mapper;

import com.platformcommons.studentmanagement.dto.CourseDTO;
import com.platformcommons.studentmanagement.entity.Course;

public class CourseMapper {

	public CourseMapper() {
		// TODO Auto-generated constructor stub
	}

	public static CourseDTO toDTO(Course course) {

		if (course == null) {
			return null;
		}

		return CourseDTO.builder().id(course.getId()).courseName(course.getCourseName())
				.description(course.getDescription()).courseType(course.getCourseType()).duration(course.getDuration())
				.topics(course.getTopics()).build();
	}

}
