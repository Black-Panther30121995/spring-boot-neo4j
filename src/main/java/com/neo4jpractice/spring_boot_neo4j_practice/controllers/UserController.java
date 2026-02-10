package com.neo4jpractice.spring_boot_neo4j_practice.controllers;

import java.security.Principal;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.neo4jpractice.spring_boot_neo4j_practice.models.User;
import com.neo4jpractice.spring_boot_neo4j_practice.objects.UserDTO;
import com.neo4jpractice.spring_boot_neo4j_practice.requests.CreateUserRequest;
import com.neo4jpractice.spring_boot_neo4j_practice.services.UserService;

@RestController
@RequestMapping("/api/v1/auth")
public class UserController {
	
	private final UserService userService;
	
	public UserController(UserService userService)
	{
		this.userService=userService;
	}
	
	@GetMapping("/me")
	public String loggedInUser(Principal principal)
	{
		return principal.getName();
	}
	
	@PostMapping("/register")
	public ResponseEntity<UserDTO> signUp(@RequestBody CreateUserRequest request)
	{
		User user=userService.createUser(request);
		UserDTO responseUser=new UserDTO(user.getName(),user.getUsername(),user.getRoles());
		return new ResponseEntity<>(responseUser,HttpStatus.CREATED);
	}
}
