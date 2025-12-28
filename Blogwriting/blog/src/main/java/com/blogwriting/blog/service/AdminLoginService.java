package com.blogwriting.blog.service;

import java.util.List;

import com.blogwriting.blog.model.AdminLogin;
import com.blogwriting.blog.model.Register;


public interface AdminLoginService {


AdminLogin Insert(AdminLogin r);
void delete(int id);
AdminLogin update(int id,AdminLogin r);
AdminLogin search(int id);
List<AdminLogin>getAll();

List<AdminLogin> login(String emailid,String password);
}