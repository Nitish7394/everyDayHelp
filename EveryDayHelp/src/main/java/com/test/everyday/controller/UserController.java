package com.test.everyday.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.test.everyday.entity.Admin;
import com.test.everyday.entity.Booking;
import com.test.everyday.entity.Contacts;
import com.test.everyday.entity.Employee;
import com.test.everyday.entity.UserDetails;
import com.test.everyday.service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
public class UserController {
	private final UserService userService;
	
	public UserController(UserService userService) {
		super();
		this.userService = userService;
	}
	@GetMapping("/registerUser")
	public String registerUser() {
		return "user/registerUser";
	}
	@PostMapping("/registerUser")
	public String registerUser(UserDetails user,RedirectAttributes rda,@RequestParam("profilepic") MultipartFile pic) {
		userService.register(user,pic);
		rda.addFlashAttribute("msg","You have been registered, ThankYou!");		
		return "redirect:/registerUser";
	}
	@GetMapping("/userLogin")
	public String adminLogin() {
		return "user/user_login";
	}
	@PostMapping("/userLogin")
	public String userLogin(@RequestParam String email,@RequestParam String password, Model model, HttpSession session,RedirectAttributes rd) {
		UserDetails userDetails=userService.userLogin(email,password);     
		if(userDetails!=null) {
			model.addAttribute("user", userDetails);   
			session.setAttribute("userKey", userDetails);   
			return "user/User_home";
		}
		rd.addFlashAttribute("msg", "Invalid Email/Password");
		return "redirect:/userLogin";   
	}
	@GetMapping("/userHome")
	public String userHome(HttpSession session, Model model) {
	    UserDetails user = (UserDetails) session.getAttribute("userKey");

	    if (user == null) {
	        return "redirect:/userLogin";  // If not logged in
	    }

	    model.addAttribute("user", user);
	    return "user/User_home";  // This must match the HTML filename
	}

	@GetMapping("/editByUser")
	public String editUser(HttpSession session ,Model model) {
		UserDetails user = (UserDetails)session.getAttribute("userKey");
		model.addAttribute("user", user);
		return "user/editByUser";	
	}

//	@PostMapping("/editByUser")
//	public String editUserFinal(@ModelAttribute UserDetails modifiedUser, HttpSession session) {
//	    userService.editByUserFinal(modifiedUser);
//	    session.setAttribute("userKey", modifiedUser); // update session
//	    return "redirect:/userLogin"; 
//	}
	@PostMapping("/editByUser")
	public String editUserFinal(@ModelAttribute UserDetails modifiedUser,@RequestParam("profilepic") MultipartFile pic,HttpSession session,RedirectAttributes rd) {
	    userService.editByUserFinal(modifiedUser, pic);
	    session.setAttribute("userKey", modifiedUser);  
	    rd.addFlashAttribute("msg2", "Profile updated successfully!");
	    return "redirect:/userLogin";
	}

	
	
	@GetMapping({"userLogout"})
	public String userHome(HttpSession session,RedirectAttributes rd) {
		session.removeAttribute("userKey");
		session.invalidate();
		rd.addFlashAttribute("msg1", "Successfully LogOut");
		return "redirect:/userLogin";	
	}
	
	
	 @GetMapping("/all-services")
	    public String allServicesPage() {
	        return "user/allServices";
	    }

	    @GetMapping("/fetch-services")
	    public String fetchServices(@RequestParam String type,
	                                @RequestParam String serviceType,
	                                Model model) {
	        Employee employees = userService.getSingleEmployee(type, serviceType);
	        model.addAttribute("employees", employees);
	        return "user/allServices";
	    }

	    @PostMapping("/book/service")
	    public String bookService(@RequestParam("employeeType") String empType,
	                              @RequestParam("serviceType") String serviceType,
	                              RedirectAttributes redirectAttributes) {
	        return "redirect:/book?employeeType=" + empType + "&serviceType=" + serviceType;
	    }

	    
	    
	    @GetMapping("/book")
	    public String showBookingForm(@RequestParam String serviceType,
	                                  @RequestParam String employeeType,
	                                  Model model,
	                                  HttpSession session,
	                                  RedirectAttributes rd) {
	        UserDetails user = (UserDetails) session.getAttribute("userKey");

	        if (user == null) {
	            rd.addFlashAttribute("msg", "Please log in to book a service.");
	            return "redirect:/userLogin";  // Redirect to login
	        }

	        Booking booking = new Booking();
	        booking.setServiceType(serviceType);
	        booking.setEmployeeType(employeeType);
	        booking.setEmail(user.getEmail());

	        model.addAttribute("booking", booking);
	        return "user/bookingForm";
	    }


	    @PostMapping("/book/submit")
	    public String handleBookingSubmit(@ModelAttribute Booking booking,
	                                      RedirectAttributes redirectAttributes) {
	        userService.saveBooking(booking);
	        redirectAttributes.addFlashAttribute("msg", "Booking submitted successfully!");
	        return "redirect:/userHome";
	    }

}
