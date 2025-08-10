package com.test.everyday.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String serviceType;
    private String employeeType;
    private String email;

    private String userMessage;
    private String adminMessage;

    private String status;
    
    private LocalDate date;

	public Booking(Integer id, String serviceType, String employeeType, String email, String userMessage,
			String adminMessage, String status, LocalDate date) {
		super();
		this.id = id;
		this.serviceType = serviceType;
		this.employeeType = employeeType;
		this.email = email;
		this.userMessage = userMessage;
		this.adminMessage = adminMessage;
		this.status = status;
		this.date = date;
	}

	public Booking() {
		super();
	}

	public String getServiceType() {
		return serviceType;
	}

	public void setServiceType(String serviceType) {
		this.serviceType = serviceType;
	}

	public String getEmployeeType() {
		return employeeType;
	}

	public void setEmployeeType(String employeeType) {
		this.employeeType = employeeType;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getUserMessage() {
		return userMessage;
	}

	public void setUserMessage(String userMessage) {
		this.userMessage = userMessage;
	}

	public String getAdminMessage() {
		return adminMessage;
	}

	public void setAdminMessage(String adminMessage) {
		this.adminMessage = adminMessage;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

    // Getters and Setters
    
}

