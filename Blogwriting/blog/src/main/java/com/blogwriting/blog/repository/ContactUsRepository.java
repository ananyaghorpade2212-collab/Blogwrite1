package com.blogwriting.blog.repository;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.blogwriting.blog.model.ContactUs;


	@Repository
	@Qualifier("ConRepo")
	public interface ContactUsRepository extends JpaRepository<ContactUs,Integer>{

	}


