package com.neo4jpractice.spring_boot_neo4j_practice.controllers;

import java.security.Principal;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.neo4jpractice.spring_boot_neo4j_practice.models.Course;
import com.neo4jpractice.spring_boot_neo4j_practice.objects.CourseDTO;
import com.neo4jpractice.spring_boot_neo4j_practice.objects.CourseEnrollmentDTO;
import com.neo4jpractice.spring_boot_neo4j_practice.queryresults.CourseEnrollmentQueryResult;
import com.neo4jpractice.spring_boot_neo4j_practice.requests.CourseEnrollmentRequest;
import com.neo4jpractice.spring_boot_neo4j_practice.services.CourseEnrollmentService;
import com.neo4jpractice.spring_boot_neo4j_practice.services.LessonsService;

@RestController
@RequestMapping("/api/v1/enrollments")
public class CourseEnrollmentController {
	private final CourseEnrollmentService courseEnrollmentService;
	private final LessonsService lessonsService;
	
	public CourseEnrollmentController(CourseEnrollmentService courseEnrollmentService, LessonsService lessonsService) {
		this.courseEnrollmentService = courseEnrollmentService;
		this.lessonsService = lessonsService;
	}
	
	@GetMapping("/")
	public ResponseEntity<List<CourseDTO>> enrollments(Principal principal)
	{
		List<Course> courses=courseEnrollmentService.getAllEnrolledCoursesByUsername(principal.getName());
		
		List<CourseDTO> responseCourses=courses.stream().map(
				(course)->{
					CourseDTO responseCourse=new CourseDTO(course.getIdentifier(),course.getTitle(),course.getTeacher());
					responseCourse.setLessons(lessonsService.getAllLessonsByCourseIdentifier(course.getIdentifier()));
					responseCourse.setEnrolled(true);
					return responseCourse;
				}).collect(Collectors.toList());
		
		return new ResponseEntity<>(responseCourses,HttpStatus.OK);
	}
	
	@PostMapping("/")
	public ResponseEntity<CourseEnrollmentDTO> enrollIn(@RequestBody CourseEnrollmentRequest request,Principal principal)
	{
		CourseEnrollmentQueryResult enrollmentQueryResult= courseEnrollmentService.enrollIn(principal.getName(), request.getIdentifier());
		
		CourseEnrollmentDTO responseEnrollment=new CourseEnrollmentDTO(
				enrollmentQueryResult.getUser().getUsername(),
				enrollmentQueryResult.getUser().getName()
				,enrollmentQueryResult.getCourse());
		
		return new ResponseEntity<>(responseEnrollment,HttpStatus.OK);
		
	}

}
