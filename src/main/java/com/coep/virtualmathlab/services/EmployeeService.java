package com.coep.virtualmathlab.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coep.virtualmathlab.dao.EmployeeDao;
import com.coep.virtualmathlab.entities.Employee;

@Service
public class EmployeeService {
	
	@Autowired
    private EmployeeDao employeeDao;
	
	public Employee saveEmployee(Employee employee) {
		// TODO Auto-generated method stub
		Employee employee2=employeeDao.save(employee);
		return employee2;
	}

	public Employee getEmployeeById(int id) {
		// TODO Auto-generated method stub
		Employee employee=employeeDao.findById(id);
		return employee;
	}

	public List<Employee> getAllEmployee() {
		// TODO Auto-generated method stub
		List<Employee>employees=employeeDao.findAll();
		return employees;
	}

	public Employee updateEmployeeById(Employee employee, int id) {
		// TODO Auto-generated method stub
		Employee employee2=employeeDao.findById(id);
		if(employee2!=null) {
			employee2.setfName(employee.getfName());
			employee2.setlName(employee.getlName());
			employee2.setDOB(employee.getDOB());
			
			Employee result=employeeDao.save(employee2);
			
			return result;
		}
		return null;
	}

	public Employee deleteEmployeeById(int id) {
		// TODO Auto-generated method stub
		Employee employee=employeeDao.findById(id);
		if(employee!=null) {
			employeeDao.deleteById(id);
			return employee;
		}
		return null;
	}

}
