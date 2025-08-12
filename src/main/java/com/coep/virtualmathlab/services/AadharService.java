package com.coep.virtualmathlab.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coep.virtualmathlab.dao.AadharDao;
import com.coep.virtualmathlab.entities.Aadhar;

@Service
public class AadharService {
	
	@Autowired
	private AadharDao aadharDao;

	public Aadhar saveAadhar(Aadhar aadhar) {
		Aadhar aadhar3=aadharDao.save(aadhar);
		return aadhar3;
	}

	public Aadhar getAadharById(int aadharNo) {
		Aadhar aadhar3=aadharDao.findById(aadharNo);
		return aadhar3;
		
	}

	public List<Aadhar> getAllAadharRecord() {
	List<Aadhar> aadhar3=aadharDao.findAll();
		return aadhar3;
	}

	public Aadhar updateAadhar(int aadharNo, Aadhar aadhar) {
	Aadhar aadhar3=aadharDao.findById(aadharNo);
	aadhar3.setFirstName(aadhar.getFirstName());
	aadhar3.setLastName(aadhar.getLastName());
	aadhar3.setAddress(aadhar.getAddress());
	Aadhar result=aadharDao.save(aadhar3);
		return result;
	}

}
