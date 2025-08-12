package com.coep.virtualmathlab.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coep.virtualmathlab.dao.UserDao;
import com.coep.virtualmathlab.entities.User;

@Service
public class UserService {

	 @Autowired
	private UserDao userdao;
	 
//	public User addUser(User user) {
//		User result=userdao.save(user);
//		return result;
//	}

	public User createUser(User user) {
		// TODO Auto-generated method stub
		return userdao.save(user);
	}
	
//	 public User createUser(User user) {
//	        return userDAO.save(user);
//	    }

}
