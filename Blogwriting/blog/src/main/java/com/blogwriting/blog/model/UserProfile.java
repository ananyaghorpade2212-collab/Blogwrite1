package com.blogwriting.blog.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
@Entity
public class UserProfile {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int userid;
	@NotBlank(message="Name must be not blank")
	@Pattern(regexp="^[a-zA-z\s]+$",message="Name must contain alphabets")
	private String name;
	@NotBlank(message="Email must be not blank")
	@Email(message="Invalid emailid")
	private String emailid;
	@NotBlank(message="Birth Date must be not blank")
	@Pattern(message="Invalid Birth Date", regexp = "DD-MM-YY")
	private String birthdate;
	private String photo;
	private String shortbio;
	public int getRegid() {
		return userid;
	}
	public void setRegid(int userid) {
		this.userid = userid;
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
	public String getBirthdate() {
		return birthdate;
	}
	public void setBirthdate(String birthdate) {
		this.birthdate = birthdate;
	}
	public String getPhoto() {
		return photo;
	}
	public void setPhoto(String photo) {
		this.photo = photo;
	}
	public String getShortbio() {
		return shortbio;
	}
	public void setShortbio(String shortbio) {
		this.shortbio = shortbio;
	}
	
	
}


