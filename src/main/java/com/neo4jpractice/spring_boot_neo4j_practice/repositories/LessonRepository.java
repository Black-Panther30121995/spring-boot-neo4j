package com.neo4jpractice.spring_boot_neo4j_practice.repositories;

import java.util.List;

import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;

import com.neo4jpractice.spring_boot_neo4j_practice.models.Lesson;

public interface LessonRepository extends Neo4jRepository<Lesson,Long>{
	
	@Query("MATCH (n:Course {identifier: $identifier})<-[:BELONGS_TO]-(lessons:Lesson) RETURN lessons;")
	List<Lesson> findLessonsByCourseIdentifier(String identifier);
}
