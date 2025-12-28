package com.blogwriting.blog.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.blogwriting.blog.exception.ResourceNotFoundException;
import com.blogwriting.blog.model.BlogWriting;
import com.blogwriting.blog.model.ContactUs;
import com.blogwriting.blog.model.Register;
import com.blogwriting.blog.repository.ContactUsRepository;
import com.blogwriting.blog.repository.RegisterRepository;

@Service
public class ContactUsServiceImpl implements ContactUsService {
    @Autowired
    @Qualifier("ConRepo")
    private ContactUsRepository ConRepo;
    
	@Override
	public ContactUs Insert(ContactUs r) {
		// TODO Auto-generated method stub
		return ConRepo.save(r);
	}

	@Override
	public void delete(int id) {
		ContactUs r=ConRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not found"+id));
		ConRepo.deleteById(id);
		
		
	}

	@Override
	public ContactUs update(int id, ContactUs r) {
		ContactUs rold=ConRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not found"+id));
				rold.setName(r.getName());	
				
				rold.setEmail(r.getEmailid());
				rold.setName(r.getName());
				rold.setMobile(r.getMobile());
				rold.setContent(r.getContent());
				return ConRepo.save(rold);
			}
	

	@Override
	public ContactUs search(int id) {
		ContactUs rold=ConRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not found"+id));
				
		return rold;
	}

	@Override
	public List<ContactUs> getAll() {
		// TODO Auto-generated method stub
		return  ConRepo.findAll();
	}

}
