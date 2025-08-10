package com.test.everyday.service;

import java.io.File;
import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.autoconfigure.batch.BatchProperties.Jdbc;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.test.everyday.entity.Admin;
import com.test.everyday.entity.Booking;
import com.test.everyday.entity.Contacts;
import com.test.everyday.entity.Employee;
import com.test.everyday.entity.UserDetails;
import com.test.everyday.repository.BookingRepository;
import com.test.everyday.repository.UserRepository;

@Service
public class UserService {
	
	@Autowired
	JdbcTemplate template;
	
	
	
	
private UserRepository userRepository;



private final BCryptPasswordEncoder passwordEncoder;


public UserService(UserRepository userRepository) {
	
	this.passwordEncoder = new BCryptPasswordEncoder();
	
	this.userRepository = userRepository;
}

public void register(UserDetails user, MultipartFile file) {     // photo bhi upload krne ke liye
	try {
		String projectRoot=System.getProperty("user.dir");
		System.out.println("project root is "+projectRoot);
		// Define folder name inside project
		String folderName="uploads";
		
		String uploadPath=projectRoot+File.separator+ folderName;
		System.out.println("Uploaded path is "+uploadPath);
		
		File uploadDir=new File(uploadPath);
		if(!uploadDir.exists()) {
			uploadDir.mkdirs();
			System.out.println("Created upload folder at:"+uploadDir.getAbsolutePath());
		}
		
		// Get file name from the multi part
		String originalFilename=file.getOriginalFilename();
		System.out.println("File name is "+originalFilename);
		String uniqueFilename=System.currentTimeMillis()+"_"+originalFilename;
		
		File destinationFile=new File(uploadDir,uniqueFilename);
		file.transferTo(destinationFile);
		System.out.println("Image saved to "+destinationFile.getAbsolutePath());
		
		String DB_PATH=folderName+"/"+uniqueFilename;
		user.setPic(DB_PATH);
		
		String encryptedPassword=passwordEncoder.encode(user.getPassword());
		System.out.println("password after encryption "+encryptedPassword);
		user.setPassword(encryptedPassword);// setting encrypted password
		
		userRepository.save(user);	
	}
	catch(IOException ie) {
		System.out.println("Image upload failed");
		ie.printStackTrace();
	}
	
	
	
}


// user login using jdbc templates
public UserDetails userLogin(String email, String rawPassword) {
  String sql="select * from user_details where email=?";     // where email=?,password=?;
  UserDetails user=null;
  try {
	    user=template.queryForObject(sql, new RowMapper<UserDetails>() {

			@Override
			public UserDetails mapRow(ResultSet rs, int rowNum) throws SQLException {
			UserDetails ud=new UserDetails();
			//email, address, name, password, phone, pic
				ud.setAddress(rs.getString("address"));
				ud.setName(rs.getString("name"));
				ud.setPhone(rs.getString("phone"));
				ud.setEmail(rs.getString("email"));
				ud.setPic(rs.getString("pic"));
				ud.setPassword(rs.getString("password"));    // no need to send password 
				return ud;    // it might be null if email and password does not match
			}
	    	
	    }, email);
	    
	    // verify password using BCrypt
	    BCryptPasswordEncoder encoder=new BCryptPasswordEncoder();
	    boolean passwordMatches=encoder.matches(rawPassword, user.getPassword());
	    if(passwordMatches) {
	    	// user.setPassword(null);  // optional:clear password before returning
	    	return user;  
	    }
	    else {
	    	return null;  // password incorrect
	    }
	  
	  
  }
  catch(EmptyResultDataAccessException erda) {
	  erda.printStackTrace();
  }
	
  return user;
}





//public void editByUserFinal(UserDetails modifiedUser) {
//    
//    UserDetails existingUser = userRepository.findById(modifiedUser.getEmail()).orElse(null);
//    
//    if (existingUser != null) {
//        // Update only editable fields
//        existingUser.setName(modifiedUser.getName());
//        existingUser.setPhone(modifiedUser.getPhone());
//        existingUser.setAddress(modifiedUser.getAddress());
//        
//        userRepository.save(existingUser); // Save updated user
//    }
//}
public void editByUserFinal(UserDetails modifiedUser, MultipartFile file) {
    UserDetails existingUser = userRepository.findById(modifiedUser.getEmail()).orElse(null);

    if (existingUser != null) {
        existingUser.setName(modifiedUser.getName());
        existingUser.setPhone(modifiedUser.getPhone());
        existingUser.setAddress(modifiedUser.getAddress());

        
        if (!file.isEmpty()) {
            try {
                String projectRoot = System.getProperty("user.dir");
                String folderName = "uploads";
                String uploadPath = projectRoot + File.separator + folderName;

                File uploadDir = new File(uploadPath);
                if (!uploadDir.exists()) uploadDir.mkdirs();

                String originalFilename = file.getOriginalFilename();
                String uniqueFilename = System.currentTimeMillis() + "_" + originalFilename;

                File destinationFile = new File(uploadDir, uniqueFilename);
                file.transferTo(destinationFile);

                String DB_PATH = folderName + "/" + uniqueFilename;
                existingUser.setPic(DB_PATH);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        userRepository.save(existingUser);
    }
}
public Employee getSingleEmployee(String employeeType, String serviceType) {
    String sql = "SELECT * FROM employee WHERE employee_type = ? AND service_type = ? LIMIT 1";

    try {
        return template.queryForObject(sql, new RowMapper<Employee>() {
            @Override
            public Employee mapRow(ResultSet rs, int rowNum) throws SQLException {
                Employee emp = new Employee();
                emp.setEmployeeId(rs.getString("employee_id"));
                emp.setName(rs.getString("name"));
                emp.setPhone(rs.getString("phone"));
                emp.setQualification(rs.getString("qualification"));
                emp.setExperience(rs.getString("experience"));
                emp.setGender(rs.getString("gender"));
                emp.setEmployee_type(rs.getString("employee_type"));
                emp.setService_type(rs.getString("service_type"));
                emp.setEmployee_pic(rs.getString("employee_pic"));
                emp.setCharges(rs.getString("charges"));
                emp.setDescription(rs.getString("description"));
                return emp;
            }
        }, employeeType, serviceType);

    } catch (EmptyResultDataAccessException e) {
        // No employee found
        return null;
    }
}


@Autowired
private BookingRepository bookingRepository;

public void saveBooking(Booking booking) {
    booking.setStatus("Pending");
    booking.setAdminMessage("Not reviewed yet");
    booking.setDate(LocalDate.now());
    bookingRepository.save(booking);
}





//public UserDetails userLogin(String email, String pass) {
//     UserDetails userDetails=userRepository.findByEmailAndPassword(email, pass);
//	return userDetails;
//}




}
