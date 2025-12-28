package com.blogwriting.blog.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.blogwriting.blog.exception.ResourceNotFoundException;
import com.blogwriting.blog.model.AdminLogin;
import com.blogwriting.blog.repository.AdminLoginRepository;
@Service
public class AdminLoginServiceImpl implements AdminLoginService{
     @Autowired
     @Qualifier("admiRepo")
     private AdminLoginRepository admiRepo;
	@Override
	public AdminLogin Insert(AdminLogin r) {
		// TODO Auto-generated method stub
		return admiRepo.save(r);
	}

	@Override
	public void delete(int id) {
		AdminLogin r=admiRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not found"+id));
				admiRepo.deleteById(id);
	}

	@Override
	public AdminLogin update(int id, AdminLogin r) {
		AdminLogin rold=admiRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not found"+id));
				rold.setEmailid(r.getEmailid());
				rold.setPassword(r.getPassword());
				return admiRepo.save(rold);
	}

	@Override
	public AdminLogin search(int id) {
		AdminLogin rold=admiRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not found"+id));
		return rold;
	}

	@Override
	public List<AdminLogin> getAll() {
		return admiRepo.findAll();
	}

	@Override
	public List<AdminLogin> login(String emailid, String password) {
		// TODO Auto-generated method stub
		return admiRepo.findAllByEmailidAndPassword(emailid, password);
	}

	

}
