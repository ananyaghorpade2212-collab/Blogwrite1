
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

import com.blogwriting.blog.model.AdminLogin;
import com.blogwriting.blog.service.AdminLoginService;
import com.blogwriting.blog.service.RegisterService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins="http://localhost:4200")
@RequestMapping("/api/")
public class AdminLoginController {
	
	@Autowired
	private AdminLoginService es;
	
	
    @GetMapping("/AdminLogin")
    public List<AdminLogin> getallemps() {
    	List<AdminLogin>ls=es.getAll();
		return ls; 
    }
    
    @PostMapping("/AdminLogin")
	public ResponseEntity<AdminLogin> addem (@Valid @RequestBody AdminLogin e)
	{
    	AdminLogin em=es.Insert(e);
		return new ResponseEntity<AdminLogin>(em,HttpStatus.CREATED);
	}
	
	@DeleteMapping("/AdminLogin/{admiid}")
	public ResponseEntity<Void>del(@PathVariable("admiid")int admiid)
	{
		es.delete(admiid);
		return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
	}
	
	@PutMapping("/AdminLogin/{admiid}")
	public ResponseEntity<AdminLogin>update(@PathVariable("admiid")int admiid,@Valid @RequestBody AdminLogin emp)
	{
		AdminLogin em=es.update(admiid,emp);
		return new ResponseEntity<AdminLogin>(em,HttpStatus.OK);
	}
	
	@GetMapping("/AdminLogin/{admiid}")
	public ResponseEntity<AdminLogin>search(@PathVariable("admiid")int admiid)
	{
		AdminLogin em=es.search(admiid);
		return new ResponseEntity<AdminLogin>(em,HttpStatus.OK);
	}
	@GetMapping("/AdminLogin/{emailid}")
	public ResponseEntity<List<AdminLogin>>login(@PathVariable("emailid")String emailid,@PathVariable("password")String password)
	{
		List<AdminLogin> em=es.login(emailid,password);
		return new ResponseEntity <List<AdminLogin>>(em,HttpStatus.OK);
	}
}