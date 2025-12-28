package com.blogwriting.blog.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.blogwriting.blog.model.Register;
import com.blogwriting.blog.model.UserProfile;

	@Repository
	@Qualifier("userRepo")
	public interface UserProfileRepository extends JpaRepository<UserProfile,Integer>{
		   List<RegisterRepository>findAllByEmailid(String emailid);
		   Register findByEmailid(String emailid);

	}


