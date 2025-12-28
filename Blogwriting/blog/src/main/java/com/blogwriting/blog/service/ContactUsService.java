package com.blogwriting.blog.service;

import java.util.List;

import com.blogwriting.blog.model.ContactUs;

public interface ContactUsService {
	ContactUs Insert(ContactUs r);
	void delete(int id);
	ContactUs update(int id,ContactUs r);
	ContactUs search(int id);
	List<ContactUs>getAll();
}
