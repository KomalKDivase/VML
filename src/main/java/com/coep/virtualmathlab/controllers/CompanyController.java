package com.coep.virtualmathlab.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.coep.virtualmathlab.common.ApiResponse;
import com.coep.virtualmathlab.entities.Company;
import com.coep.virtualmathlab.services.CompanyService;

@RestController
@RequestMapping("company")
public class CompanyController {
	
	@Autowired
	private CompanyService companyService;
	
	@PostMapping("/save")
	public Company createCompany(@RequestBody Company company) {
		Company result= companyService.createCompany(company);
		return result;
	}
	
	
	@GetMapping("/getAll")
	public List<Company> getAllCompany(){
		List<Company> result= companyService. getAllCompany();
		return result;
	}
	
//	@GetMapping("/get")
//	public Company getCompanyById(@RequestParam(value = "id") int id) {
//		Company result= companyService.getCompanyById(id);
//		return result;
//	}
	
//	@PutMapping("/update")
//	public Company updateCompany(@Param(value = "id") int id, @RequestBody Company company) {
//		Company result=companyService.updateCompany(company, id);
//		return result;
//	}
//	
//	@DeleteMapping("/delete")
//	public Company deleteCompanyById(@RequestParam(value="id")int id) {
//		Company result=companyService.deleteCompanyById(id);
//		return result;
//	}
	
	@PostMapping("/savedata")
	public ResponseEntity<ApiResponse<?>> saveCompany(@RequestBody Company company){
		try {
			Company result= companyService.saveCompany(company);
			ApiResponse<Company> response=new ApiResponse<Company>(
					"company record saved suceessfully", 
					HttpStatus.OK, 
					result);
			 return ResponseEntity.ok(response);
			
		} catch (Exception e) {
			// TODO: handle exception
			ApiResponse<String> errorResponse=new ApiResponse<String>(
					"An error occurred while adding the user ", 
					HttpStatus.INTERNAL_SERVER_ERROR, 
					e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
		}
		
	}
	
	@GetMapping("/findAll")
	public ResponseEntity<ApiResponse<?>> getAllCompany1(){
		try {
			List<Company> result=companyService.getAllCompany1();
			ApiResponse<List<Company>> response=new ApiResponse<List<Company>>(
					"All record fetched sucessfully..", 
					HttpStatus.ACCEPTED, 
					result);
			return ResponseEntity.ok(response);
			
		} catch (Exception e) {
			// TODO: handle exception
			ApiResponse<String> errorResponse=new ApiResponse<String>(
					"An error occured while fetching the record..", 
					HttpStatus.INTERNAL_SERVER_ERROR, 
					e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
		}
		
		
	}
	
	@GetMapping("/getRecord")
	public ResponseEntity<ApiResponse<?>> getCompanyById1(@RequestParam(value = "id") int id){
		try {
			
			Company result=companyService.getCompanyById1(id);
			ApiResponse<Company> response=new ApiResponse<Company>(
					"Record fetched sucessfully..", 
					HttpStatus.ACCEPTED, 
					result);
			return ResponseEntity.ok(response);
			
		} catch (Exception e) {
			// TODO: handle exception
			ApiResponse<String> errorResponse=new ApiResponse<String>(
					"An error occured while fetching the record..",
					HttpStatus.INTERNAL_SERVER_ERROR, 
					e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
			
		}
		
		
	}
	
	@PutMapping("/updateRecord")
	public ResponseEntity<ApiResponse<?>> updateCompany1(@RequestBody Company company, @RequestParam(value = "id") int id){
		try {
			Company result=companyService.updateCompany1(company, id);
			ApiResponse<Company> response=new ApiResponse<Company>(
					"Record updated sucessfully...", 
					HttpStatus.OK, 
					result);
			
			return ResponseEntity.ok(response);
			
		} catch (Exception e) {
			// TODO: handle exception
			ApiResponse<String> errorResponse=new ApiResponse<String>(
					"Record not found", 
					HttpStatus.NOT_FOUND, 
					e.getMessage());
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
			
		}
		
		
	}
	
	@DeleteMapping("/deleteRecord")
	public ResponseEntity<ApiResponse<?>> deleteCompanyById1(@RequestParam(value = "id") int id){
		try {
			Company result=companyService.deleteCompanyById1(id);
			ApiResponse<Company> response=new ApiResponse<Company>(
					"Company record deleted sucessfully...", 
					HttpStatus.OK, 
					result);
			return ResponseEntity.ok(response);
		} catch (Exception e) {
			// TODO: handle exception
			ApiResponse<String> erroResponse=new ApiResponse<String>(
					"Company record is not found", 
					HttpStatus.NOT_FOUND, 
					e.getMessage());
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erroResponse);
		}
		
		
	}
	
//	updated code by using ExceptionHandler 
	
	
	@PostMapping("/savenewdata")
	public ResponseEntity<ApiResponse<?>> saveCompany1(@RequestBody Company company) {
	    Company result = companyService.saveCompany(company);
	    ApiResponse<Company> response = new ApiResponse<>(
	            "Company record saved successfully",
	            HttpStatus.OK,
	            result
	    );
	    return ResponseEntity.ok(response);
	}
	
	@GetMapping("/getallnewdata")
	public ResponseEntity<ApiResponse<?>>getAllCompany11(){
		List<Company>comList=companyService.getAllCompany();
		ApiResponse<List<Company>>response=new ApiResponse<List<Company>>(
				"Company all record fetched sucessfully..", 
				HttpStatus.OK, 
				comList);
		
		return ResponseEntity.ok(response);
		
	}
	
	@GetMapping("/getdata")
	public ResponseEntity<ApiResponse<?>>getCompanyById(@RequestParam(value = "id") int id){
		Company result=companyService.getCompanyById(id);
		ApiResponse<Company>response=new ApiResponse<Company>(
				"Company record fetched sucessfully..", 
				HttpStatus.OK, 
				result);
		return ResponseEntity.ok(response);
		
	}
	
	@PutMapping("/updaterecord")
	public ResponseEntity<ApiResponse<?>>updateCompany(@RequestBody Company company, int id){
		Company company2=companyService.updateCompany(company,id);
		ApiResponse<Company>response=new ApiResponse<Company>(
				"Company record updated sucessfully..", 
				HttpStatus.OK, 
				company2);
		return ResponseEntity.ok(response);
		
	}
	
	@DeleteMapping("/deleterecord")
	public ResponseEntity<ApiResponse<?>>deleteCompany(@RequestParam(value = "id") int id){
		Company company=companyService.deleteCompanyById(id);
		ApiResponse<Company>response=new ApiResponse<Company>(
				"Company record deleted sucessfully..", 
				HttpStatus.FOUND, 
				company);
		return ResponseEntity.ok(response);
		
	}

}



