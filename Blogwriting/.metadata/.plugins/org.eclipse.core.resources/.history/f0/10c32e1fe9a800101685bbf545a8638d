package com.blogwriting.blog.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
@Entity
public class AdminLogin {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
 @NotBlank(message="Emailid must be not blank")
	@Email(message="Invalid email")
	private String emailid;
	@NotBlank(message="Password must be not blank")
	@Pattern(regexp="^[a-zA-Z0-1!@#$%^&*]{8,12}$",message="weak password")
	private String password;
	
	public String getEmailid() {
		return emailid;
	}
	public void setEmailid(String emailid) {
		this.emailid = emailid;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	

}
