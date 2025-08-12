package com.coep.virtualmathlab;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.web.servlet.WebMvcAutoConfiguration;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class VirtualmathlabApplication {

	public static void main(String[] args) {
		SpringApplication.run(VirtualmathlabApplication.class, args);
	}
    
	
//	public WebMvcAutoConfiguration corsConfiguration() {
//		return new WebMvcAutoConfiguration() {
//			@override
//			public void addCorsMappings
//		};
//		
//	}
}
