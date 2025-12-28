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

import com.blogwriting.blog.model.ContactUs;
import com.blogwriting.blog.model.UserProfile;
import com.blogwriting.blog.service.ContactUsService;
import com.blogwriting.blog.service.UserProfileService;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
@RestController
@CrossOrigin(origins="http://localhost:4200")
@RequestMapping("/api/") 
public class UserProfileController {
	@Autowired
	private UserProfileService es;
	// GET all employees
    @GetMapping("/UserProfile")
    public List<UserProfile> getallemps() {
    	List<UserProfile>ls=es.getAll();
		return ls;
    }
    
    @PostMapping("/UserProfile")
	public ResponseEntity<UserProfile> addem (@Valid @RequestBody UserProfile e)
	{
    	UserProfile em=es.Insert(e);
		return new ResponseEntity<UserProfile>(em,HttpStatus.CREATED);
	}
	
	@DeleteMapping("/UserProfile/{Userid}")
	public ResponseEntity<Void>del(@PathVariable("Userid")int Userid)
	{
		es.delete(Userid);
		return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
	}
	
	@PutMapping("/UserProfile/{Userid}")
	public ResponseEntity<UserProfile>update(@PathVariable("Userid")int Userid,@Valid @RequestBody UserProfile emp)
	{
		UserProfile em=es.update(Userid,emp);
		return new ResponseEntity<UserProfile>(em,HttpStatus.OK);
	}
	
	@GetMapping("/UserProfile/{Userid}")
	public ResponseEntity<UserProfile>search(@PathVariable("Userid")int Userid)
	{
		UserProfile em=es.search(Userid);
		return new ResponseEntity<UserProfile>(em,HttpStatus.OK);
	
	
	
}
}
