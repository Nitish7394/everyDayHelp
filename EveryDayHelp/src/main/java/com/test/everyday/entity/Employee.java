package com.test.everyday.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="employee")
public class Employee {
@Id
private String employeeId;
private String name;
private String phone;
private String qualification;
private String experience;
private String gender;
private String employee_type;   // drop down
private String service_type;    // long term service, short term service radio button
private String employee_pic;   // employee folder for image
private String  charges;
private String description;   // Textarea
public String getEmployeeId() {
	return employeeId;
}
public void setEmployeeId(String employeeId) {
	this.employeeId = employeeId;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getPhone() {
	return phone;
}
public void setPhone(String phone) {
	this.phone = phone;
}
public String getQualification() {
	return qualification;
}
public void setQualification(String qualification) {
	this.qualification = qualification;
}
public String getExperience() {
	return experience;
}
public void setExperience(String experience) {
	this.experience = experience;
}
public String getGender() {
	return gender;
}
public void setGender(String gender) {
	this.gender = gender;
}
public String getEmployee_type() {
	return employee_type;
}
public void setEmployee_type(String employee_type) {
	this.employee_type = employee_type;
}
public String getService_type() {
	return service_type;
}
public void setService_type(String service_type) {
	this.service_type = service_type;
}
public String getEmployee_pic() {
	return employee_pic;
}
public void setEmployee_pic(String employee_pic) {
	this.employee_pic = employee_pic;
}
public String getCharges() {
	return charges;
}
public void setCharges(String charges) {
	this.charges = charges;
}
public String getDescription() {
	return description;
}
public void setDescription(String description) {
	this.description = description;
}
public Employee(String employeeId, String name, String phone, String qualification, String experience, String gender,
		String employee_type, String service_type, String employee_pic, String charges, String description) {
	super();
	this.employeeId = employeeId;
	this.name = name;
	this.phone = phone;
	this.qualification = qualification;
	this.experience = experience;
	this.gender = gender;
	this.employee_type = employee_type;
	this.service_type = service_type;
	this.employee_pic = employee_pic;
	this.charges = charges;
	this.description = description;
}
public Employee() {
	super();
	// TODO Auto-generated constructor stub
}

	
}
