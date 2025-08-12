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
import com.coep.virtualmathlab.entities.Student;
import com.coep.virtualmathlab.services.StudentService;

@RestController
@RequestMapping("student")
public class StudentController {
	
	@Autowired
	private StudentService studentService;
	
	@PostMapping("/saveStd")
	public ResponseEntity<ApiResponse<?>>saveStudent(@RequestBody Student student){
		try {
			Student result=studentService.saveStudent(student);
			ApiResponse<Student>resposne=new ApiResponse<Student>(
					"Student data saved sucessfully...", 
					HttpStatus.OK, 
					result);
			return ResponseEntity.ok(resposne);
			
		} catch (Exception e) {
			// TODO: handle exception
			ApiResponse<String> errorResponse=new ApiResponse<String>(
					"student data not saved sucessfully..", 
					HttpStatus.INTERNAL_SERVER_ERROR, 
					e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
		}
		
		
	}
	
	@GetMapping("/getStd")
	public ResponseEntity<ApiResponse<?>>getStudentById(@RequestParam int stdId){
		try {
			Student result=studentService.getStudentById(stdId);
			
			if(result==null) {
				throw new RuntimeException("Given id "+stdId+" not found");
			}
			
			ApiResponse<Student> response=new ApiResponse<Student>(
					"Student id fetched sucessfully...", 
					HttpStatus.FOUND, 
					result);
			return ResponseEntity.ok(response);
			
		} catch (Exception e) {
			// TODO: handle exception
			ApiResponse<String>erroResponse=new ApiResponse<String>(
					"Student id is not fetched sucessfully..", 
					HttpStatus.NOT_FOUND, 
					e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(erroResponse);
		}
	
		
	}
	
	
	@GetMapping("/getAll")
	public ResponseEntity<ApiResponse<?>>getAllStudent(){
		try {
		List<Student>result=studentService.getAllStudent();
		ApiResponse<List<Student>>response=new ApiResponse<List<Student>>(
				"All student data fetcehd sucessfully...", 
				HttpStatus.FOUND, 
				result);
			return ResponseEntity.ok(response);
			
		} catch (Exception e) {
			// TODO: handle exception
			ApiResponse<String>errorResponse=new ApiResponse<String>(
					"All student data not fetched sucessfully..", 
					HttpStatus.NOT_FOUND, 
					e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
		}
		
		
	}
	
	@PutMapping("/updateStd")
	public ResponseEntity<ApiResponse<?>>updateStudentById(@RequestBody Student student, @RequestParam int stdId){
		try {
			Student result=studentService.updateStudentById(student, stdId);
			if(result==null) {
				throw new RuntimeException("Student Id "+stdId+" not found");
			}
			ApiResponse<Student>response=new ApiResponse<Student>(
					"Student data updated sucessfully...", 
					HttpStatus.OK, 
					result);
			return ResponseEntity.ok(response);
			
		} catch (Exception e) {
			// TODO: handle exception
			ApiResponse<String>errorRseponse=new ApiResponse<String>(
					"Student data not updated sucessfully..", 
					HttpStatus.NOT_FOUND, 
					e.getMessage());
			
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorRseponse);
		}
		
	}
	
	
	@DeleteMapping("/deleteStd")
	public ResponseEntity<ApiResponse<?>>deleteStudentById(@RequestParam int stdId){
		try {
			Student result=studentService.deleteStudentById(stdId);
			if(result==null) {
				throw new RuntimeException("Student stdId "+stdId+" not found");
			}
			
			ApiResponse<Student>response=new ApiResponse<Student>(
					"Student id is deleted sucessfully...", 
					HttpStatus.OK, 
					result);
			
			return ResponseEntity.ok(response);
			
		} catch (Exception e) {
			// TODO: handle exception
			ApiResponse<String>errorResponse=new ApiResponse<String>(
					"Student id is not deleted..", 
					HttpStatus.NOT_FOUND, 
					e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
		}
		
		
	}
	
	

}
