package com.neo4jpractice.spring_boot_neo4j_practice.services;

import java.util.List;

import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.neo4jpractice.spring_boot_neo4j_practice.models.Course;
import com.neo4jpractice.spring_boot_neo4j_practice.repositories.CourseRepository;

@Service
public class CourseService {
	private final CourseRepository courseRepository;
	
	public CourseService(CourseRepository courseRepository)
	{
		this.courseRepository=courseRepository;
	}
	
	public List<Course> getAllCourses(){
		return courseRepository.findAll();
	}
	
	public Course getCourseByIdentifier(String identifier)
	{
		return courseRepository.findCourseByIdentifier(identifier).orElseThrow(()->new ResponseStatusException(HttpStatusCode.valueOf(404)));
	}
}
