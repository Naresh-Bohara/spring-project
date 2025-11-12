package com.bwa.springbootproject.service;

import com.bwa.springbootproject.model.User;

public interface UserService {
 void userSignup(User user);
 User loginUser(String un, String psw);
}
