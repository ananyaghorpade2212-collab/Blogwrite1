package com.blogwriting.blog.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Entity
public class BlogWriting {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int blogid;
	@NotBlank(message="Title must be not blank")
	@Pattern(regexp="^[a-zA-z\s]+$",message="Title must contain alphabets")
	private String Title;
	private String Date;
	@NotBlank(message="information must be not blank")
	private String information;
	public int getblogid() {
		return blogid;
	}
	public void setRegid(int blogid) {
		this.blogid = blogid;
	}
	public String getTitle() {
		return Title;
	}
	public void setTitle(String title) {
		Title = title;
	}
	public String getDate() {
		return Date;
	}
	public void setDate(String date) {
		Date = date;
	}
	public String getInformation() {
		return information;
	}
	public void setInformation(String information) {
		this.information = information;
	}
	
}


