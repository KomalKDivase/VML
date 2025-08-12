package com.coep.virtualmathlab.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coep.virtualmathlab.dao.StudentDao;
import com.coep.virtualmathlab.entities.Student;

@Service
public class StudentService {

	@Autowired
	private StudentDao studentDao;
	
	
	public Student saveStudent(Student student) {
		Student student2=studentDao.save(student);
		return student2;
	}


	public Student getStudentById(int stdId) {
		Student student=studentDao.findById(stdId);
		return student;
	}


	public List<Student> getAllStudent() {
		List<Student>students=studentDao.findAll();
		return students;
	}


	public Student updateStudentById(Student student, int stdId) {
		// TODO Auto-generated method stub
		Student student2=studentDao.findById(stdId);
		if(student2!=null) {
			student2.setFirstName(student.getFirstName());
			student2.setLastName(student.getLastName());
			student2.setAddress(student.getAddress());
			
			Student result=studentDao.save(student2);
			return result;
		}
		return null;
	}


	public Student deleteStudentById(int stdId) {
		// TODO Auto-generated method stub
		Student student=studentDao.findById(stdId);
		if(student!=null) {
			studentDao.deleteById(stdId);
			return student;
		}
		return null;
	}

}
