package com.prashant.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.prashant.entity.Post;
import com.prashant.entity.User;
import com.prashant.repository.PostRepo;
import com.prashant.repository.UserRepo;

@RestController
@RequestMapping("/posts")
public class PostController {

	   @Autowired
	    private UserRepo userRepo;

	    @Autowired
	    private PostRepo postRepo;

	@PostMapping
	public Post add(@RequestParam Long userId, @RequestBody Post p)
	{
		User u = userRepo.findById(userId).orElseThrow();
		p.setUser(u);
		return postRepo.save(p);
	}

	@GetMapping
	public List<Post> all() 
	{
		return postRepo.findAll();
	}

	@GetMapping("/{id}")
	public Post get(@PathVariable Long id) 
	{
		return postRepo.findById(id).orElseThrow();
	}

	@PutMapping("/{id}")
	public Post update(@PathVariable Long id, @RequestBody Post newP)
	{
		Post p = postRepo.findById(id).orElseThrow();
		p.setTitle(newP.getTitle());
		p.setContent(newP.getContent());
		return postRepo.save(p);
	}

	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id) 
	{
		postRepo.deleteById(id);
	}

}
