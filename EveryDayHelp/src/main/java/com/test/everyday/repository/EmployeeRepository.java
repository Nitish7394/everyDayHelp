package com.test.everyday.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.test.everyday.entity.Employee;
import com.test.everyday.entity.UserDetails;

public interface EmployeeRepository extends JpaRepository<Employee, String> {
	Employee findByEmployeeId(String employeeId);

	
}
