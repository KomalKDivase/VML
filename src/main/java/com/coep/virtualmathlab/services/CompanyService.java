package com.coep.virtualmathlab.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.coep.virtualmathlab.dao.CompanyDao;
import com.coep.virtualmathlab.entities.Company;

@Service
public class CompanyService {

	@Autowired
	private CompanyDao companyDao;
	
	public Company createCompany(Company company) {
		// TODO Auto-generated method stub
		Company result=companyDao.save(company);
		return result;
	}

	public List<Company> getAllCompany() {
		// TODO Auto-generated method stub
		List<Company>result=companyDao.findAll();
		return result;
	}

	public Company getCompanyById(int id) {
		// TODO Auto-generated method stub
	Company result= companyDao.findById(id);
	return result;
	}

	public Company updateCompany(Company company , int id) {
		Company company1 = companyDao.findById(id);
			company1.setName(company.getName());
			company1.setLocation(company.getLocation());
			Company result= companyDao.save(company1);
		return result;
	}

	public Company deleteCompanyById(int id) {
		// TODO Auto-generated method stub
		Company company1=companyDao.findById(id);
		if(company1!=null) {
			companyDao.deleteById(id);
			return company1;
		}
		return null;
	}

//	Updated code
	
	public Company saveCompany(Company company) {
		// TODO Auto-generated method stub
		Company company2=companyDao.save(company);
		return company2;
	}

	public List<Company> getAllCompany1() {
		// TODO Auto-generated method stub
		List<Company> company2=companyDao.findAll();
		return company2;
	}

	public Company getCompanyById1(int id) {
		// TODO Auto-generated method stub
		Company company2=companyDao.findById(id);
		return company2;
	}

	public Company updateCompany1(Company company, int id) {
		// TODO Auto-generated method stub
		Company company2=companyDao.findById(id);
		company2.setName(company.getName());
		company2.setLocation(company.getLocation());
		Company result=companyDao.save(company2);
		return result;
	}

	public Company deleteCompanyById1(int id) {
		// TODO Auto-generated method stub
		Company company2=companyDao.findById(id);
		if(company2!=null) {
			companyDao.deleteById(id);;
			
			return company2;
		}
		return null;
	}

	
	

}
