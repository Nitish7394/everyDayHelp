package com.test.everyday.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.test.everyday.entity.Admin;
import com.test.everyday.entity.AdminNotice;
import com.test.everyday.entity.Contacts;
import com.test.everyday.entity.Employee;
import com.test.everyday.entity.UserDetails;
import com.test.everyday.service.AdminService;

import jakarta.servlet.http.HttpSession;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("admin")

@RequiredArgsConstructor
public class AdminController {
	private final AdminService adminService;
	 
//	@NonNull
//	private String name;
	
//public AdminController(AdminService adminService) {
//		super();
//		this.adminService = adminService;
//	}
@GetMapping({"/","/adminLogin"})
public String adminLogin() {
	return "admin/admin_login";
}
//@GetMapping({"adminHome"})
//public String adminHome(HttpSession session,Model model) {
//	Admin admin=(Admin)session.getAttribute("adminKey");
//	model.addAttribute("adminInfo", admin);
//	
//	return "admin/admin_home";
//}
@GetMapping("/addEmployee")
public String addEmployee() {	
	return "admin/addEmployee";
}
@PostMapping("/addEmployee")
public String addEmployee(Employee employee,RedirectAttributes rda,@RequestParam("pic") MultipartFile pic) {

	adminService.addEmplyoee(employee,pic);

	rda.addFlashAttribute("msg","Employee is added");		
	return "redirect:/admin/addEmployee";
}

@GetMapping("addNotice")
public String addNotice(Model model) {
	AdminNotice notice=new AdminNotice();    // ek blank object
	model.addAttribute("noticeObj",notice);   // use bhr do
	return "admin/admin_Notice";
}

@PostMapping("postNotice")
public String addNotice(@ModelAttribute AdminNotice notice,RedirectAttributes redirectAttributes) {
	
	adminService.addNotice(notice);
	redirectAttributes.addFlashAttribute("msg", "Notice posted successfully!");
	return "redirect:/admin/addNotice";	
}
//@GetMapping("allNotices")
//public String allNotices(HttpSession seesion,Model model,RedirectedAttributes rd) {
//	
//	List
//	
//	
//}
@GetMapping("allUsers")
public String allUsers(HttpSession session,Model model,RedirectAttributes rd) {
	List<UserDetails> userList=adminService.allUsers();
	model.addAttribute("users",userList);
	Admin admin=(Admin)session.getAttribute("adminKey");
	if(admin!=null) {
		model.addAttribute("adminInfo",admin);
		return "admin/all_users";
	}
	else {
		rd.addFlashAttribute("msg", "Unauthorized access , please do login first");
		return "redirect:/admin/adminLogin"; 
	}
//	return "admin/all_users";
}
@GetMapping("allContacts")
public String allContacts(HttpSession session, Model model,RedirectAttributes rd) {
	List<Contacts> contactList=adminService.allContacts();
	model.addAttribute("contacts", contactList);
	Admin admin=(Admin)session.getAttribute("adminKey");
	if(admin!=null) {
		model.addAttribute("adminInfo",admin);
		return "admin/all_contacts";
	}
	else {
		rd.addFlashAttribute("msg", "Unauthorized access , please do login first");
		return "redirect:/admin/adminLogin"; 
	}
//	return "admin/all_contacts";
}
@GetMapping("allEmployees")
public String allEmployees(HttpSession session,  Model model,  RedirectAttributes rd) {
	List<Employee> employeeList=adminService.allEmployees();
	model.addAttribute("employees", employeeList);
	Admin admin=(Admin)session.getAttribute("adminKey");
	if(admin!=null) {
		model.addAttribute("adminInfo",admin);
		return "admin/all_employee";
	}
	else {
		rd.addFlashAttribute("msg", "Unauthorized access , please do login first");
		return "redirect:/admin/adminLogin";
	}
}
@PostMapping("adminLogin")
public String adminLogin(@RequestParam String email,@RequestParam("password") String pass, Model model, HttpSession session,RedirectAttributes rd) {
	Admin admin=adminService.adminLogin(email,pass);     // returning object of that entity
	if(admin!=null) {
		model.addAttribute("adminInfo", admin);   // forward-> only on admin_home
		session.setAttribute("adminKey", admin);   // track admin for multiple request
		return "admin/admin_home";
	}
	rd.addFlashAttribute("msg", "Invalid Email/Password");
	return "redirect:/admin/adminLogin";   // redirect takes endpoint (only get mapping)
}


@GetMapping("adminHome")
public String adminHome(HttpSession session,Model model, RedirectAttributes rd) {
	Admin admin=(Admin)session.getAttribute("adminKey");
	if(admin!=null) {
		model.addAttribute("adminInfo",admin);
		return "admin/admin_home";
	}
	else {
		rd.addFlashAttribute("msg", "Unauthorized access , please do login first");
		return "redirect:/admin/adminLogin"; 
	}
}


@GetMapping({"adminLogout"})
public String adminHome(HttpSession session,RedirectAttributes rd) {
	session.removeAttribute("adminKey");
	session.invalidate();
	rd.addFlashAttribute("msg","Successfully LogOut");
	return "redirect:/admin/adminLogin";	
}

@GetMapping("deleteUser")
public String deleteUser(@RequestParam String email,Model model) {
	adminService.deleteUser(email);
//	return "admin/all_users";  // blank  page kholega
	return "redirect:/admin/allUsers";    //  ye allUsers get pr jayega aur pura page layega
}

@GetMapping("deleteEmployee")
public String deleteEmployee(@RequestParam String employeeId,Model model) {
	adminService.deleteEmployee(employeeId);
	return "redirect:/admin/allEmployees";    
}

@GetMapping("deleteContact")
public String deleteContact(@RequestParam Integer contact_id,Model model) {
	adminService.deleteContact(contact_id);

	return "redirect:/admin/allContacts";    
}


@GetMapping("/editUser")
public String editUser(@RequestParam String email, Model model) {
	UserDetails user= adminService.editUser(email);
	model.addAttribute("user", user);
	return "admin/edit_user";	
}

@PostMapping("/editUser")
public String editUserFinal(@ModelAttribute UserDetails modifiedUser) {
	adminService.editUserFinal(modifiedUser);
	return "redirect:/admin/allUsers";
}

@GetMapping("/editEmployee")
public String editEmployee(@RequestParam String employeeId,Model model) {
	Employee employee=adminService.editEmployee(employeeId);
	model.addAttribute("employee", employee);
	return "admin/edit_employee";
}

@PostMapping("/editEmployee")
public String editEmployeeFinal(@ModelAttribute Employee employee) {
	adminService.editEmployeeFinal(employee);
	return "redirect:/admin/allEmployees";
}


}
