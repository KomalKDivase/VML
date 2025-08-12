
package com.coep.virtualmathlab.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.coep.virtualmathlab.common.ApiResponse;
import com.coep.virtualmathlab.entities.User;
import com.coep.virtualmathlab.services.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;




@RestController
@CrossOrigin(origins = "*")
@RequestMapping("VirtualMathsLab/api/user")
public class UserController {

	@Autowired
	private UserService userservice;
	
	
	@PostMapping
	public User createUser(@RequestBody User user) {
		return userservice.createUser(user);
	}
	
//	 @PostMapping
//	    public User createUser(@RequestBody User user) {
//	        return userService.createUser(user);
//	    }
	
//	@PostMapping("/adduser")
//    public ResponseEntity<ApiResponse<?>> addUser(@RequestBody User user) {
//        try {
//            User result = userservice.addUser(user); 
//            // Create a success response object with User data
//            ApiResponse<User> response = new ApiResponse<>(
//                "User added successfully", 
//                HttpStatus.OK.value(), 
//                result
//            );  
//            return ResponseEntity.ok(response);
//        } catch (Exception e) {
//            // Handle exceptions and send a detailed error response
//            ApiResponse<String> errorResponse = new ApiResponse<>(
//                "An error occurred while adding the user", 
//                HttpStatus.INTERNAL_SERVER_ERROR.value(), 
//                e.getMessage()
//            );          
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
//        }
//    }
//	  
	  
//	@PostMapping("/adduser")
//	public User addUser(@RequestBody User user) {
//		
//		User result=userservice.addUser(user);
//		return result;
//	}
	
	@GetMapping("/getData")
	public String getMethodName() {
		return "Hi.....";
	}
	
	@GetMapping("/normal")
	public ResponseEntity<String> normalUSer(){
		return ResponseEntity.ok("Hi I am Normal User");
	}
	
}
