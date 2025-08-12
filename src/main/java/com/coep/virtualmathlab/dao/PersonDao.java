package com.coep.virtualmathlab.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.coep.virtualmathlab.entities.Person;
import java.util.List;


public interface PersonDao extends JpaRepository<Person, Integer> {
	Person  findById(int id);

}
