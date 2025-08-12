package com.coep.virtualmathlab.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.coep.virtualmathlab.common.ApiResponse;
import com.coep.virtualmathlab.entities.Person;
import com.coep.virtualmathlab.services.PersonService;

@RestController
@RequestMapping("person")
public class PersonController {
	
	@Autowired
	private PersonService personService;
	
	@PostMapping("/save")
	public ResponseEntity<ApiResponse<?>> savePerson(@RequestBody Person person){
		try {
		Person person2=personService.savePerson(person);
		ApiResponse<Person> response=new ApiResponse<Person>(
				"Person record saved successfully...", 
				HttpStatus.OK, 
				person2);
		return ResponseEntity.ok(response);
			
			
		} catch (Exception e) {
			// TODO: handle exception
			ApiResponse<String> erroApiResponse=new ApiResponse<String>(
					"Person record not saved successfully...", 
					HttpStatus.INTERNAL_SERVER_ERROR, 
					e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(erroApiResponse);
//			
		}
		
		}
	
	@GetMapping("/getAll")
	public ResponseEntity<ApiResponse<?>> getAllRecords(){
		try {
		List<Person> person2=personService.getAllRecords();
		ApiResponse<List<Person>>response=new ApiResponse<List<Person>>(
				"All person records fetched sucessfully...", 
				HttpStatus.OK, 
				person2);
		
	     return ResponseEntity.ok(response);
			
		} catch (Exception e) {
			ApiResponse<String> errorApiResponse=new ApiResponse<String>(
					"All person records not fetched sucessfully...", 
					HttpStatus.INTERNAL_SERVER_ERROR, 
					e.getMessage());
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorApiResponse);
		}
		
		
	}
	
	@GetMapping("/getRecordById")
	public ResponseEntity<ApiResponse<?>> getPersonById(@RequestParam int id){
		try {
			Person person2=personService.getPersonById(id);
			ApiResponse<Person> response=new ApiResponse<Person>(
					"Person record fetched sucessfully..", 
					HttpStatus.OK, 
					person2);
			return ResponseEntity.ok(response);
			
		} catch (Exception e) {
			ApiResponse<String>errorApiResponse=new ApiResponse<String>(
					"Person record not fetched sucessfully..", 
					HttpStatus.NOT_FOUND, 
					e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorApiResponse);
		}
		
		
	}
	
	@PostMapping("/update")
	public ResponseEntity<ApiResponse<?>> updatePerson(@RequestParam(value = "id") int id,@RequestBody Person person){
		try {
			Person person3=personService.updatePerson(id, person);
			ApiResponse<Person>response=new ApiResponse<Person>(
					"Person record updated sucessfully..", 
					HttpStatus.OK, 
					person3);
			return ResponseEntity.ok(response);
			
		} catch (Exception e) {
			// TODO: handle exception
			ApiResponse<String>errorApiResponse=new ApiResponse<String>(
					"Person record not updated sucessfully..", 
					HttpStatus.NOT_FOUND, 
					e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorApiResponse);
		}
		
		
	}
	
	
	
		
	}
	
	


