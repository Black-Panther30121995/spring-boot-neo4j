package com.neo4jpractice.spring_boot_neo4j_practice.controllers;

import java.security.Principal;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.neo4jpractice.spring_boot_neo4j_practice.models.Course;
import com.neo4jpractice.spring_boot_neo4j_practice.objects.CourseDTO;
import com.neo4jpractice.spring_boot_neo4j_practice.services.CourseEnrollmentService;
import com.neo4jpractice.spring_boot_neo4j_practice.services.CourseService;
import com.neo4jpractice.spring_boot_neo4j_practice.services.LessonsService;

@RestController
@RequestMapping("/api/v1/courses")
public class CourseController {
	private final CourseService courseService;
	private final LessonsService lessonsService;
	private final CourseEnrollmentService courseEnrollmentService;
	
	public CourseController(CourseService courseService, LessonsService lessonsService,CourseEnrollmentService courseEnrollmentService)
	{
		this.lessonsService=lessonsService;
		this.courseService=courseService;
		this.courseEnrollmentService=courseEnrollmentService;
	}
	@GetMapping("/")
	public ResponseEntity<List<CourseDTO>> courseIndex(Principal principal)
	{
		List<Course> courses=courseService.getAllCourses();
		List<CourseDTO> responseCourses=courses.stream().map(
				(course)->{
					CourseDTO responseCourse=new CourseDTO(course.getIdentifier(),course.getTitle(),course.getTeacher());
					responseCourse.setLessons(lessonsService.getAllLessonsByCourseIdentifier(course.getIdentifier()));
					
					if(principal!=null)
					{
						responseCourse.setEnrolled(courseEnrollmentService.getEnrollmentStatus(principal.getName(),course.getIdentifier()));
					}
					
					return responseCourse;
				}).collect(Collectors.toList());
		
		return new ResponseEntity<>(responseCourses,HttpStatus.OK);
	}
	
	@GetMapping("/{identifier}")
	public ResponseEntity<CourseDTO> courseDetails(@PathVariable String identifier)
	{
		Course course=courseService.getCourseByIdentifier(identifier);
		CourseDTO responseCourse=new CourseDTO(course.getIdentifier(),course.getTitle(),course.getTeacher());
		
		responseCourse.setLessons(lessonsService.getAllLessonsByCourseIdentifier(course.getIdentifier()));
		
		return new ResponseEntity<>(responseCourse,HttpStatus.OK);
	}
}
