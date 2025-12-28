package com.blogwriting.blog.service;

import java.util.List;

import com.blogwriting.blog.model.BlogWriting;

public interface BlogWritingService {
	BlogWriting Insert(BlogWriting r);
	void delete(int id);
	BlogWriting update(int id,BlogWriting r);
	BlogWriting search(int id);
	List<BlogWriting>getAll();
}
