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

import com.blogwriting.blog.model.Register;
import com.blogwriting.blog.service.RegisterService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins="http://localhost:4200")
@RequestMapping("/api/")

public class RegisterController {


	@Autowired
	private RegisterService es;
	
	// GET all employees
    @GetMapping("/Register")
    public List<Register> getallemps() {
    	List<Register>ls=es.getAll();
		return ls;
    }
    
    @PostMapping("/Register")
	public ResponseEntity<Register> addem (@Valid @RequestBody Register e)
	{
    	Register em=es.insert(e);
		return new ResponseEntity<Register>(em,HttpStatus.CREATED);
	}
	
	@DeleteMapping("/Register/{regid}")
	public ResponseEntity<Void>del(@PathVariable("regid")int regid)
	{
		es.delete(regid);
		return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
	}
	
	@PutMapping("/Register/{regid}")
	public ResponseEntity<Register>update(@PathVariable("regid")int regid,@Valid @RequestBody Register emp)
	{
		Register em=es.update(regid,emp);
		return new ResponseEntity<Register>(em,HttpStatus.OK);
	}
	
	@GetMapping("/Register/{regid}")
	public ResponseEntity<Register>search(@PathVariable("regid")int regid)
	{
		Register em=es.search(regid);
		return new ResponseEntity<Register>(em,HttpStatus.OK);
	}
	
	@GetMapping("/Register/{emailid}/{password}")
	public ResponseEntity<List<Register>>login(@PathVariable("emailid")String emailid,@PathVariable("password")String password)
	{
		List<Register> em=es.login(emailid,password);
		return new ResponseEntity<List<Register>>(em,HttpStatus.OK);
	}
	
	@GetMapping("/Register/{emailid}")
	public ResponseEntity<Register>findByEmailid(@PathVariable("emailid")String email)
	{
		Register em=es.findByEmailid(email);
		return new ResponseEntity<Register>(em,HttpStatus.OK);
	}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
