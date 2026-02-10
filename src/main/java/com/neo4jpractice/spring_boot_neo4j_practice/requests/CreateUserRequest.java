package com.neo4jpractice.spring_boot_neo4j_practice.requests;

import lombok.Data;

@Data
public class CreateUserRequest {
	private String name;
	private String username;
	private String password;
	private String roles;
	
	public CreateUserRequest(String name, String username, String password, String roles)
	{
		this.name=name;
		this.username=username;
		this.password=password;
		this.roles=roles;
	}
}
