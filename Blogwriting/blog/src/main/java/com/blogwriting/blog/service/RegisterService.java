package com.blogwriting.blog.service;

import java.util.List;

import com.blogwriting.blog.model.Register;

public interface RegisterService {
Register insert(Register r);
void delete(int id);
Register update(int id,Register r);
Register search(int id);
List<Register>getAll();
List<Register> login(String emailid,String password);
Register searchByEmailid(String emailid);
Register findByEmailid(String emailid);
}
