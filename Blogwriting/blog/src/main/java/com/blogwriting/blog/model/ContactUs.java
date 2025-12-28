package com.blogwriting.blog.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Entity
public class ContactUs {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int contid;
	@NotBlank(message="Name must be not blank")
	@Pattern(regexp="^[a-zA-z\s]+$",message="Name must contain alphabets")
	private String name;
	@NotBlank(message="Email must be not blank")
	@Email(message="Invalid emailid")
	private String emailid;
	@NotBlank(message="mobile no must be not blank")
	
	private String mobile;
	private String content;
	
	public int getcontid() {
		return contid;
	}
	public void setRegid(int contid) {
		this.contid = contid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmailid() {
		return emailid;
	}
	public void setEmail(String emailid) {
		this.emailid = emailid;
	}
	public String getMobile() {
		return mobile;
	}
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}
	public String getContent() {
		return content;
	}
	public void setContent(String content) {
		this.content = content;
	}
	
	
	
}


