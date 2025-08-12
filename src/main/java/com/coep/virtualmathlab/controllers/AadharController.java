package com.coep.virtualmathlab.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.coep.virtualmathlab.entities.Aadhar;
import com.coep.virtualmathlab.services.AadharService;

@RestController
@RequestMapping("Aadhar")
public class AadharController {
	
	@Autowired
	private AadharService aadharService;
	
	@PostMapping("/save")
	public Aadhar saveAadhar(@RequestBody Aadhar aadhar) {
		Aadhar aadhar2=aadharService.saveAadhar(aadhar);
		return aadhar2;
		
	}
	
	@GetMapping("/getById")
	public Aadhar getAadharById(@RequestParam(value = "aadharNo") int aadharNo) {
		Aadhar aadhar2=aadharService.getAadharById(aadharNo);
		return aadhar2;
		
	}
	
	@GetMapping("/getAll")
	public List<Aadhar> getAllAadharRecord() {
		List<Aadhar> aadhar2=aadharService.getAllAadharRecord();
		return aadhar2;
		
	}
	
	@PostMapping("/update")
	public Aadhar updateAadhar(@RequestParam(value = "aadharNo") int aadharNo, Aadhar aadhar) {
		Aadhar aadhar2=aadharService.updateAadhar(aadharNo, aadhar);
		return aadhar2;
		
	}
	
	

}
