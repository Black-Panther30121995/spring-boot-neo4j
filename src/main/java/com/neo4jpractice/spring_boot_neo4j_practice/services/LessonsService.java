package com.neo4jpractice.spring_boot_neo4j_practice.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.neo4jpractice.spring_boot_neo4j_practice.models.Lesson;
import com.neo4jpractice.spring_boot_neo4j_practice.repositories.LessonRepository;

@Service
public class LessonsService {
	private final LessonRepository lessonRepository;
	
	public LessonsService(LessonRepository lessonRepository)
	{
		this.lessonRepository=lessonRepository;
	}
	
	public List<Lesson> getAllLessonsByCourseIdentifier(String idetifier)
	{
		return lessonRepository.findLessonsByCourseIdentifier(idetifier);
	}
	
}
