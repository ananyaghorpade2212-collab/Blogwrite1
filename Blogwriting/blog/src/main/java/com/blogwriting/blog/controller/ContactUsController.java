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
import com.blogwriting.blog.service.ContactUsService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins="http://localhost:4200")
@RequestMapping("/api/") 
public class ContactUsController {
	@Autowired
	private ContactUsService es;
	// GET all employees
    @GetMapping("/ContactUs")
    public List<ContactUs> getallemps() {
    	List<ContactUs>ls=es.getAll();
		return ls;
    }
    
    @PostMapping("/ContactUs")
	public ResponseEntity<ContactUs> addem (@Valid @RequestBody ContactUs e)
	{
    	ContactUs em=es.Insert(e);
		return new ResponseEntity<ContactUs>(em,HttpStatus.CREATED);
	}
	
	@DeleteMapping("/ContactUs/{contid}")
	public ResponseEntity<Void>del(@PathVariable("contid")int contid)
	{
		es.delete(contid);
		return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
	}
	
	@PutMapping("/ContactUs/{contid}")
	public ResponseEntity<ContactUs>update(@PathVariable("contid")int contid,@Valid @RequestBody ContactUs emp)
	{
		ContactUs em=es.update(contid,emp);
		return new ResponseEntity<ContactUs>(em,HttpStatus.OK);
	}
	
	@GetMapping("/ContactUs/{contid}")
	public ResponseEntity<ContactUs>search(@PathVariable("contid")int contid)
	{
		ContactUs em=es.search(contid);
		return new ResponseEntity<ContactUs>(em,HttpStatus.OK);
	
	
	
}
	}
