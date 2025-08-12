package com.coep.virtualmathlab.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.coep.virtualmathlab.entities.Student;
import java.util.List;


public interface StudentDao extends JpaRepository<Student, Integer>{
	
	Student findById(int stdId);

}
