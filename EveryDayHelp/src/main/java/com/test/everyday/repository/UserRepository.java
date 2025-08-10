package com.test.everyday.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.test.everyday.entity.Admin;
import com.test.everyday.entity.Employee;
import com.test.everyday.entity.UserDetails;

public interface UserRepository extends JpaRepository<UserDetails, String> {
	public UserDetails findByEmailAndPassword(String email, String password);
	void deleteByEmail(String email);
	
	UserDetails findByEmail(String email);  // custom method
	
	
}
