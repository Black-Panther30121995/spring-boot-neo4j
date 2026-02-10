package com.neo4jpractice.spring_boot_neo4j_practice.queryresults;

import com.neo4jpractice.spring_boot_neo4j_practice.models.Course;
import com.neo4jpractice.spring_boot_neo4j_practice.models.User;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CourseEnrollmentQueryResult {
	private User user;
	private Course course;
	
}
