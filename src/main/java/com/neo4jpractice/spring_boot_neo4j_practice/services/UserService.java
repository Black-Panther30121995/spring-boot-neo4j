package com.neo4jpractice.spring_boot_neo4j_practice.services;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.neo4jpractice.spring_boot_neo4j_practice.models.User;
import com.neo4jpractice.spring_boot_neo4j_practice.repositories.UserRepository;
import com.neo4jpractice.spring_boot_neo4j_practice.requests.CreateUserRequest;

@Service
public class UserService {
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	
	public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder)
	{
		this.userRepository=userRepository;
		this.passwordEncoder=passwordEncoder;
	}
	
	public User createUser(CreateUserRequest request)
	{
		User user=new User();
		user.setName(request.getName());
		user.setUsername(request.getUsername());
		user.setRoles(request.getRoles());
		user.setPassword(passwordEncoder.encode(request.getPassword()));
		try {
		userRepository.save(user);
		}
		catch(Exception e)
		{
			 if (e.getMessage().contains("already exists")) {
			        throw new RuntimeException("Email already registered");
			    }
			    throw e;
		}
		return user;
	}
}
