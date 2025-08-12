package com.coep.virtualmathlab.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.coep.virtualmathlab.entities.User;

public interface UserDao extends JpaRepository<User, Integer>{

}
