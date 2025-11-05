package com.ms.emplyoyee;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class Ms1EmployeeserviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(Ms1EmployeeserviceApplication.class, args);
	}

}
