package com.coep.virtualmathlab.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.coep.virtualmathlab.entities.Aadhar;

public interface AadharDao extends JpaRepository<Aadhar, Integer> {
	Aadhar findById(int aadharNo);

}
