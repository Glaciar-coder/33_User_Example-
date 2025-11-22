package com.prashant.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.prashant.entity.Comment;
import com.prashant.repository.CommentRepo;
import com.prashant.repository.PostRepo;
import com.prashant.repository.UserRepo;

@RestController
@RequestMapping("/comments")
public class CommentController 
{
	@Autowired
    private CommentRepo commentRepo;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private PostRepo postRepo;
    
    @PostMapping
    public Comment add(@RequestParam Long postId, @RequestParam Long userId, @RequestBody Comment c)
    {
    	c.setUser(userRepo.findById(userId).orElseThrow());
    	c.setPost(postRepo.findById(postId).orElseThrow());
        return commentRepo.save(c);
    }
    
    @PutMapping("/{id}")
    public Comment update(@PathVariable Long id, @RequestBody Comment nc) 
    {
        Comment c = commentRepo.findById(id).orElseThrow();
        c.setText(nc.getText());
        return commentRepo.save(c);
    }
    
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) 
    {
        commentRepo.deleteById(id);
    }
}
