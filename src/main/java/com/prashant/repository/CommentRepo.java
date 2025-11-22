package com.prashant.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.prashant.entity.Comment;
@Repository
public interface CommentRepo extends JpaRepository<Comment, Long>{

}
