package com.blogwriting.blog.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.blogwriting.blog.model.AdminLogin;

	@Repository
	@Qualifier("admiRepo")
	public interface AdminLoginRepository extends JpaRepository<AdminLogin,Integer>{
		   List<AdminLogin> findAllByEmailidAndPassword(String emailid,String password);

	}


