package com.coep.virtualmathlab.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.coep.virtualmathlab.entities.Employee;
import java.util.List;


public interface EmployeeDao extends JpaRepository<Employee, Integer> {

	Employee findById(int id);
}
