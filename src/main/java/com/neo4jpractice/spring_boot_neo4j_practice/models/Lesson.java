package com.neo4jpractice.spring_boot_neo4j_practice.models;

import org.springframework.data.annotation.Id;
import org.springframework.data.neo4j.core.schema.GeneratedValue;
import org.springframework.data.neo4j.core.schema.Node;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Node
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Lesson {
	
	@Id @GeneratedValue
	private Long id;
	private String title;
	private String identifier;
	
}
