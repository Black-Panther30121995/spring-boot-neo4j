package com.neo4jpractice.spring_boot_neo4j_practice.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;

import com.neo4jpractice.spring_boot_neo4j_practice.models.Course;

public interface CourseRepository extends Neo4jRepository<Course,Long>{
	Optional<Course> findCourseByIdentifier(String identifier);
	
	@Query("MATCH (u:User {username: $username})-[:ENROLLED_IN]->(c:Course)"
			+ "RETURN c")
	List<Course> findAllEnrolledCoursesByUsername(String username);
}
