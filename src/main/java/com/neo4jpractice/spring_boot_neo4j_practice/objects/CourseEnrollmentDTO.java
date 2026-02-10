package com.neo4jpractice.spring_boot_neo4j_practice.objects;

import com.neo4jpractice.spring_boot_neo4j_practice.models.Course;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CourseEnrollmentDTO {
	private String username;
	private String name;
	private Course course;
}
