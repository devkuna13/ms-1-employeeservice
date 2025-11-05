package com.ms.emplyoyee.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ms.emplyoyee.entity.Employee;

public interface EmployeeRepo extends JpaRepository<Employee, Integer> {

}
