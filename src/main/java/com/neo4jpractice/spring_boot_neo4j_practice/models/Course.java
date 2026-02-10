package com.neo4jpractice.spring_boot_neo4j_practice.models;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.neo4j.core.schema.GeneratedValue;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Relationship;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Node
@NoArgsConstructor
@AllArgsConstructor
public class Course {
	@Id @GeneratedValue
	private Long id;
	private String identifier;
	private String title;
	private String teacher;
//	@Relationship(type="BELONGS_TO",direction=Relationship.Direction.INCOMING)
//	private List<Lesson> lessons=new ArrayList<>();
}
