package com.test.everyday.service;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.test.everyday.entity.Admin;
import com.test.everyday.entity.AdminNotice;
import com.test.everyday.entity.Contacts;
import com.test.everyday.entity.Employee;
import com.test.everyday.entity.UserDetails;
import com.test.everyday.repository.AdminRepository;
import com.test.everyday.repository.ContactRepository;
import com.test.everyday.repository.EmployeeRepository;
import com.test.everyday.repository.NoticeRepository;
import com.test.everyday.repository.UserRepository;

import jakarta.transaction.Transactional;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminService {

private final EmployeeRepository employeeRepository;

private final  NoticeRepository noticeRepository;

private final UserRepository userRepo;
private final AdminRepository adminRepo;
@NonNull
private final ContactRepository contactRepo;
	



	public void addEmplyoee(Employee employee, MultipartFile file) {
		try {
			String projectRoot=System.getProperty("user.dir");
			
			// Define folder name inside project
			String folderName="empPic";
			
			String uploadPath=projectRoot+File.separator+ folderName;
			
			
			File f=new File(uploadPath);
			if(!f.exists()) {
				f.mkdirs();
			}
			
			
			String originalFilename=file.getOriginalFilename();
			
			String uniqueFilename=System.currentTimeMillis()+"_"+originalFilename;
			
			File destinationFile=new File(f,uniqueFilename);
			
			file.transferTo(destinationFile);
			
			
			String DB_PATH=folderName+"/"+uniqueFilename;
			employee.setEmployee_pic(DB_PATH);
			
			
			employeeRepository.save(employee);	
		}
		catch(IOException ie) {
			System.out.println("Image upload failed");
			ie.printStackTrace();
		}
		
		
		
	}





	public void addNotice(AdminNotice notice) {
		noticeRepository.save(notice);
		
	}





	public List<UserDetails> allUsers() {
		
		
		List<UserDetails> userList=userRepo.findAll();
		return userList;
	}





	public List<Contacts> allContacts() {
		List<Contacts> contactList=contactRepo.findAll();
		return contactList;
	}





	public List<Employee> allEmployees() {
		List<Employee> employeeList=employeeRepository.findAll();
		return employeeList;
	}





	public Admin adminLogin(String email, String pass) {
		Admin admin=adminRepo.findByEmailAndPassword(email, pass);
		return admin;
	}




	
    @Transactional
	public void deleteUser(String email) {
		userRepo.deleteByEmail(email);
		
	}




    @Transactional
	public void deleteEmployee(String employeeId) {
		employeeRepository.deleteById(employeeId);
		
	}
	
    @Transactional
	public void deleteContact(Integer contact_id) {
		contactRepo.deleteById(contact_id);	
	}





	public UserDetails editUser(String email) {
		return userRepo.findByEmail(email);
		
	}

	public void editUserFinal(UserDetails modifiedUser) {
		String email=modifiedUser.getEmail();
		
		UserDetails oldUser=userRepo.findByEmail(email);
		oldUser.setName(modifiedUser.getName());
		oldUser.setPhone(modifiedUser.getPhone());
		oldUser.setAddress(modifiedUser.getAddress());
		
		userRepo.save(oldUser);
		
	}


	public Employee editEmployee(String employeeId) {
		return employeeRepository.findByEmployeeId(employeeId);
	}





	public void editEmployeeFinal(Employee employee) {
		String id=employee.getEmployeeId();
		Employee emp=employeeRepository.findByEmployeeId(id);
		emp.setExperience(employee.getExperience());
		emp.setPhone(employee.getPhone());
		emp.setQualification(employee.getQualification());
		
		employeeRepository.save(emp);
		
		
	}

}
