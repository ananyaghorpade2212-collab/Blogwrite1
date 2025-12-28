
package com.blogwriting.blog.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.blogwriting.blog.exception.ResourceNotFoundException;
import com.blogwriting.blog.model.BlogWriting;

import com.blogwriting.blog.repository.BlogWritingRepository;
@Service
public class BlogWritingServiceImpl implements BlogWritingService{
    @Autowired
    @Qualifier("blogRepo")
    private BlogWritingRepository blogRepo;
	@Override
	public BlogWriting Insert(BlogWriting r) {
		// TODO Auto-generated method stub
		return blogRepo.save(r);
	}

	@Override
	public void delete(int id) {
		BlogWriting	 r=blogRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not found"+id));
				blogRepo.deleteById(id);
		
	}

	@Override
	public BlogWriting update(int id, BlogWriting r) {
		BlogWriting rold=blogRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not found"+id));
				rold.setTitle(r.getTitle());	
				rold.setDate(r.getDate());
				rold.setInformation(r.getInformation());
				
				return blogRepo.save(rold);
	}

	@Override
	public BlogWriting search(int id) {
		BlogWriting rold=blogRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not found"+id));
				
		return rold;
	}

	@Override
	public List<BlogWriting> getAll() {
		// TODO Auto-generated method stub
		return blogRepo.findAll();
	}

}
