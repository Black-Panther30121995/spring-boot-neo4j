package com.neo4jpractice.spring_boot_neo4j_practice.objects;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserDTO {
	private String name;
	private String username;
	private String roles;
	
}
