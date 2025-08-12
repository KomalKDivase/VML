package com.coep.virtualmathlab.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coep.virtualmathlab.dao.PersonDao;
import com.coep.virtualmathlab.entities.Person;

@Service
public class PersonService {

	@Autowired
	private PersonDao personDao;
	
	public Person savePerson(Person person) {
		// TODO Auto-generated method stub
		Person person3=personDao.save(person);
		
		return person3;
	}

	public List<Person> getAllRecords() {
		// TODO Auto-generated method stub
		List<Person> person3=personDao.findAll();
		return person3;
	}

	public Person getPersonById(int id) {
		// TODO Auto-generated method stub
		Person person3=personDao.findById(id);
		return person3;
	}

	public Person updatePerson(int id, Person person) {
		// TODO Auto-generated method stub
		Person person3=personDao.findById(id);
		person3.setfName(person.getfName());
		person3.setlName(person.getlName());
		person3.setEmail(person.getEmail());
		person3.setDob(person3.getDob());
		Person person2=personDao.save(person3);
		return person2;
	}

}
