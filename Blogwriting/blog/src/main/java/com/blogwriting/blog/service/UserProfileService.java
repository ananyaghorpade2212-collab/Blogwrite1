package com.blogwriting.blog.service;

import java.util.List;


import com.blogwriting.blog.model.UserProfile;

public interface UserProfileService {
	UserProfile Insert(UserProfile r);
	void delete(int id);
	UserProfile update(int id,UserProfile r);
	UserProfile search(int id);
	List<UserProfile>getAll();
}
