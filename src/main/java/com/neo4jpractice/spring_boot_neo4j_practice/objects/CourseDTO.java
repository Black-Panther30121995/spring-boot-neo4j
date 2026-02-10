package com.neo4jpractice.spring_boot_neo4j_practice.objects;

import java.util.ArrayList;
import java.util.List;

import com.neo4jpractice.spring_boot_neo4j_practice.models.Lesson;


import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor

@Data
public class CourseDTO {
	private String identifier;
	private String title;
	private String teacher;
	private boolean isEnrolled;
	private List<Lesson> lessons=new ArrayList<>();
	
	public CourseDTO(String identifier, String title, String teacher)
	{
		this.identifier=identifier;
		this.title=title;
		this.teacher=teacher;
	}
}
