package com.neo4jpractice.spring_boot_neo4j_practice.repositories;

import java.util.Optional;

import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;

import com.neo4jpractice.spring_boot_neo4j_practice.models.User;
import com.neo4jpractice.spring_boot_neo4j_practice.queryresults.CourseEnrollmentQueryResult;

public interface UserRepository extends Neo4jRepository<User,Long>{
	
	Optional<User> findUserByUsername(String username);
	
	@Query("MATCH (u:User{username: $username}), (c:Course {identifier: $identifier}) "
			+ "RETURN EXISTS((u)-[:ENROLLED_IN]->(c))")
	Boolean findEnrollmentStatus(String username, String identifier);
	
	@Query("MATCH (user:User{username: $username})"
			+ "MATCH (course:Course {identifier: $identifier}) "
			+ "MERGE (user)-[:ENROLLED_IN]->(course) "
			+ "RETURN user AS user,course AS course")
	CourseEnrollmentQueryResult createEnrollmentRelationship(String username, String identifier);
}
