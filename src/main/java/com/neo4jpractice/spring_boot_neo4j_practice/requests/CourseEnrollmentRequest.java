package com.neo4jpractice.spring_boot_neo4j_practice.requests;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
//@AllArgsConstructor
public class CourseEnrollmentRequest {
	private String identifier;
	
}
