package com.blogwriting.blog.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.blogwriting.blog.model.BlogWriting;
import com.blogwriting.blog.model.ContactUs;
import com.blogwriting.blog.service.BlogWritingService;
import com.blogwriting.blog.service.ContactUsService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins="http://localhost:4200")
@RequestMapping("/api/") 
public class BlogWritingController {
	@Autowired
	private BlogWritingService es;
	// GET all employees
    @GetMapping("/BlogWriting")
    public List<BlogWriting> getallemps() {
    	List<BlogWriting>ls=es.getAll();
		return ls;
    }
    
    @PostMapping("/BlogWriting")
	public ResponseEntity<BlogWriting> addem (@Valid @RequestBody BlogWriting e)
	{
    	BlogWriting em=es.Insert(e);
		return new ResponseEntity<BlogWriting>(em,HttpStatus.CREATED);
	}
	
	@DeleteMapping("/BlogWriting/{blogid}")
	public ResponseEntity<Void>del(@PathVariable("blogRepo")int blogid)
	{
		es.delete(blogid);
		return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
	}
	
	@PutMapping("/BlogWriting/{blogRepo}")
	public ResponseEntity<BlogWriting>update(@PathVariable("blogid")int blogid,@Valid @RequestBody BlogWriting emp)
	{
		BlogWriting em=es.update(blogid,emp);
		return new ResponseEntity<BlogWriting>(em,HttpStatus.OK);
	}
	
	@GetMapping("/BlogWriting/{blogRepo}")
	public ResponseEntity<BlogWriting>search(@PathVariable("blogid")int blogid)
	{
		BlogWriting em=es.search(blogid);
		return new ResponseEntity<BlogWriting>(em,HttpStatus.OK);
	
	
	
}
}

	