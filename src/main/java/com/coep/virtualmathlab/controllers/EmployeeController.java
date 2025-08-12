package com.coep.virtualmathlab.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.coep.virtualmathlab.common.ApiResponse;
import com.coep.virtualmathlab.entities.Employee;
import com.coep.virtualmathlab.services.EmployeeService;

@RestController
@RequestMapping("employee")
public class EmployeeController {
	
	@Autowired
	private EmployeeService employeeService;
	
	@PostMapping("/save")
	public ResponseEntity<ApiResponse<?>>saveEmployee(@RequestBody Employee employee){
		try {
			Employee result=employeeService.saveEmployee(employee);
			ApiResponse<Employee>response=new ApiResponse<Employee>(
					"Employee data saved sucessfully.....", 
					HttpStatus.OK, 
					result);
			return ResponseEntity.ok(response);
			
		} catch (Exception e) {
			// TODO: handle exception
			ApiResponse<String>errorResponse=new ApiResponse<String>(
					"Employee Data is not saved sucessfully...", 
					HttpStatus.INTERNAL_SERVER_ERROR, 
					e.getMessage());
			
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
		}
		
		
	}
	
	@GetMapping("/getEmpData")
	public ResponseEntity<ApiResponse<?>>getEmployeeById(@RequestParam int id){
		try {
			Employee result=employeeService.getEmployeeById(id);
			
			if(result==null) {
				throw new RuntimeException("Employee with Id "+id+" not found");
			}
			
			ApiResponse<Employee>response=new ApiResponse<Employee>(
					"Employee data fetched sucessfully....", 
					HttpStatus.FOUND, 
					result);
			return ResponseEntity.ok(response);
			
		} catch (Exception e) {
			// TODO: handle exception
			ApiResponse<String>errorResponse=new ApiResponse<String>(
					"Employee data not fetched sucessfully...", 
					HttpStatus.NOT_FOUND, 
					e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
		}
		
		
	}
	
	@GetMapping("/getAllEmpData")
	public ResponseEntity<ApiResponse<?>>getAllEmployees(){
		try {
			
			List<Employee>result=employeeService.getAllEmployee();
			ApiResponse<List<Employee>>response=new ApiResponse<List<Employee>>(
					"All employee data fetched sucessfully...", 
					HttpStatus.FOUND, 
					result);
			return ResponseEntity.ok(response);
		} catch (Exception e) {
			// TODO: handle exception
			ApiResponse<String>errorResponse=new ApiResponse<String>(
					"Employee data not fetched sucessfully...", 
					HttpStatus.NOT_FOUND, 
					e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
		}
		
		
	}
	
	@PutMapping("/updateEmp")
	public ResponseEntity<ApiResponse<?>>updateEmployeeById(@RequestBody Employee employee, @RequestParam int id){
		try {
			
			Employee result=employeeService.updateEmployeeById(employee, id);
			ApiResponse<Employee>response=new ApiResponse<Employee>(
					"Employee data updated sucessfully...", 
					HttpStatus.OK, 
					result);
			return ResponseEntity.ok(response);
		} catch (Exception e) {
			// TODO: handle exception
			ApiResponse<String>errorResponse=new ApiResponse<String>(
					"Employee data not updated sucessfully...", 
					HttpStatus.NOT_FOUND, 
					e.getMessage());
			
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
		}
		
		
	}
	
	@DeleteMapping("/deleteEmp")
	public ResponseEntity<ApiResponse<?>>deleteEmployeeById(@RequestParam int id){
		try {
			Employee result=employeeService.deleteEmployeeById(id);
			if(result==null) {
				throw new RuntimeException("Employee with id "+id+" not found");
			}
			ApiResponse<Employee>response=new ApiResponse<Employee>(
					"Employee data deleted sucessfully...", 
					HttpStatus.OK, 
					result);
			return ResponseEntity.ok(response);
		} catch (Exception e) {
			// TODO: handle exception
			ApiResponse<String>errorResponse=new ApiResponse<String>(
					"Employee data not deleted sucessfully", 
					HttpStatus.NOT_FOUND, 
					e.getMessage());
			
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
		}
		
		
	}
	

}
