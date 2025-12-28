package com.blogwriting.blog.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.blogwriting.blog.exception.ResourceNotFoundException;
import com.blogwriting.blog.model.Register;
import com.blogwriting.blog.model.UserProfile;
import com.blogwriting.blog.repository.ContactUsRepository;
import com.blogwriting.blog.repository.UserProfileRepository;

@Service
public class UserProfileServiceImpl implements UserProfileService {
	@Autowired
	@Qualifier("userRepo")
    private UserProfileRepository userRepo;

	@Override
	
	public UserProfile Insert(UserProfile r) {
		// TODO Auto-generated method stub
		return userRepo.save(r);
	}

	@Override
	public void delete(int id) {
		UserProfile r=userRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not found"+id));
				userRepo.deleteById(id);
	}

	@Override
	public UserProfile update(int id, UserProfile r) {
		UserProfile rold=userRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not found"+id));
				rold.setName(r.getName());	
				rold.setEmail(r.getEmailid());
				rold.setBirthdate(r.getBirthdate());
				rold.setPhoto(r.getPhoto());
				rold.setShortbio(r.getShortbio());
				
				return userRepo.save(rold);
	}

	@Override
	public UserProfile search(int id) {
		UserProfile rold=userRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not found"+id));
				
		return rold;
	}

	@Override
	public List<UserProfile> getAll() {
		// TODO Auto-generated method stub
		return userRepo.findAll();
	}
}
