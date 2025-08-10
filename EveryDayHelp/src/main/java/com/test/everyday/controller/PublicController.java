

package com.test.everyday.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.test.everyday.entity.Contacts;
import com.test.everyday.entity.Employee;
import com.test.everyday.service.PublicService;

@Controller
public class PublicController {
	
	@Value("${app.phone}")
	String phone;
	
	private final PublicService publicService;
	
//@ModelAttribute
//public void setTitle(Model model) {
//	model.addAttribute("title","EveryDayHelp");
//}
	
public PublicController(PublicService publicService) {
		super();
		this.publicService = publicService;
	}

@GetMapping({"/","/mypage"}) 
public String home(Model model) {
	
	// controller-> View  (Use Model)
	//View->Controller 
	// To create Global data access method
	model.addAttribute("msg", "Easy Day Help Portal");
	model.addAttribute("phone", phone);
	
	return "public/home";   // it is view means .html page name
}


@GetMapping("/aboutUs")
public String aboutUs() {
	return "public/about_us";
}

@GetMapping("/services")
public String allServices() {
	return "public/all_services";
}

@GetMapping("/contactUs")
public String contactUs() {
	return "public/contact_us";
}
@GetMapping("/login")
public String userLogin() {
	return "user/user_login";
}
@PostMapping("/contactUs")
//public String addContact(Model model,Contacts contacts) {
//
//	publicService.addContact(contacts);
//	model.addAttribute("msg","ThankYou");
//	return "public/contact_us";

 
//	return "redirect:public/contactUs";     // getmapping url is used in redirect
//}
public String addContact(Contacts contacts,RedirectAttributes rda) {

	publicService.addContact(contacts);

	rda.addFlashAttribute("msg","Thankyou for contacting us");
	return "redirect:/contactUs";
}
}
