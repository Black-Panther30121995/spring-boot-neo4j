package com.neo4jpractice.spring_boot_neo4j_practice.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.neo4jpractice.spring_boot_neo4j_practice.models.Course;
import com.neo4jpractice.spring_boot_neo4j_practice.queryresults.CourseEnrollmentQueryResult;
import com.neo4jpractice.spring_boot_neo4j_practice.repositories.CourseRepository;
import com.neo4jpractice.spring_boot_neo4j_practice.repositories.UserRepository;

@Service
public class CourseEnrollmentService {
	private final CourseRepository courseRepository;
	private final UserRepository userRepository;
	
	public CourseEnrollmentService (CourseRepository courseRepository,UserRepository userRepository)
	{
		this.courseRepository=courseRepository;
		this.userRepository=userRepository;
	}
	
	public Boolean getEnrollmentStatus(String username, String identifier)
	{
		return userRepository.findEnrollmentStatus(username, identifier);
	}
	
	public CourseEnrollmentQueryResult enrollIn(String username, String identifier)
	{
		return userRepository.createEnrollmentRelationship(username, identifier);
	}
	
	public List<Course> getAllEnrolledCoursesByUsername(String username)
	{
		return courseRepository.findAllEnrolledCoursesByUsername(username);
	}
}
