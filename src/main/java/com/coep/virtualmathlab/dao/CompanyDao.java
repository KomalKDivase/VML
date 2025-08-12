package com.coep.virtualmathlab.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.coep.virtualmathlab.entities.Company;

public interface CompanyDao extends JpaRepository<Company, Integer>{
   Company findById(int id);
   Company deleteById(int id);
}
