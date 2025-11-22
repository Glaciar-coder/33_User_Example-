package com.prashant.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prashant.entity.User;
import com.prashant.repository.UserRepo;

@RestController
@RequestMapping("/users")
public class UserController 
{
	    @Autowired
	   private UserRepo userRepo;

	@PostMapping
	public User add(@RequestBody User u)
	{ 
		return userRepo.save(u);
		
	}


	@GetMapping
	public List<User> all() 
	{ 
		return userRepo.findAll();
	}   
}
