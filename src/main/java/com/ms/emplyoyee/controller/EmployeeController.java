package com.ms.emplyoyee.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.ms.emplyoyee.dto.EmployeeDto;
import com.ms.emplyoyee.service.EmployeeServices;

@RestController
public class EmployeeController {
	@Autowired
	EmployeeServices empservice;
	@GetMapping("/employees/{id}")
	public ResponseEntity<EmployeeDto> getEmployeeData(@PathVariable int id) {
		EmployeeDto empdto = empservice.getEmployeeById(id);
		return ResponseEntity.status(HttpStatus.OK).body(empdto);
	}

}
