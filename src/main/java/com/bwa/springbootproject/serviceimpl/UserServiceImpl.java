package com.bwa.springbootproject.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bwa.springbootproject.model.User;
import com.bwa.springbootproject.repository.UserRepository;
import com.bwa.springbootproject.service.UserService;
@Service
public class UserServiceImpl implements UserService{
	@Autowired
	private UserRepository userRepo;

	@Override
	public void userSignup(User user) {
		userRepo.save(user);
		
	}

	@Override
	public User loginUser(String un, String psw) {
		
		return userRepo.findByUsernameAndPassword(un, psw);
	}

}
