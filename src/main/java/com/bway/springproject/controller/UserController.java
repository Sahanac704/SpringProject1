package com.bway.springproject.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.bway.springproject.model.User;
import com.bway.springproject.repository.ProductRepository;
import com.bway.springproject.service.UserService;


import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
public class UserController {

    private final GalleryController galleryController;
	
	@Autowired
	private ProductRepository prodRepo;
	
	@Autowired
	private UserService userService;

    UserController(GalleryController galleryController) {
        this.galleryController = galleryController;
    }
	
	@GetMapping("/")
	public String index(Model model) {
		model.addAttribute("pList", prodRepo.findAll());
		return "CustomerHome";
	}
	

	@GetMapping("/login")
	public String getLogin() {
		return "LoginForm";
	}
	
	@PostMapping("/login")
	public String postLogin(@ModelAttribute User user, Model model, HttpSession session) {
		
		if(VerifyRecaptcha.verify(gCode)) {
			
			User usr = userService.userLogin(user.getUsername(), user.getPassword());
			
			if(usr!=null) {
				
				Log.info("------------user login success-------------")
				
				session.setAttribute("activeuser", usr);
				session.setMaxInactiveInterval(500);
//				model.addAttribute("username",usr.getFname());
				
				if(usr.getRole().equals("CUSTOMER")) {
					
					model.addAttribute("pList",prodRepo.findAll());
					return "CustomerHome";
				}
				
				return "Home";
			}
			model.addAttribute("message","user not found!");
			return "LoginForm";
		}
		}
		
	
	@GetMapping("/signup")
	public String getSignup() {
		return "SignupForm";
	}
	
	@PostMapping("/signup")
	public String postSignup(@ModelAttribute User user) {
		
		userService.userSignup(user);
		
		return "LoginForm";
	}
	
	@GetMapping("/logout")
	public String logout(HttpSession session) {
		
		session.invalidate(); //session kill
		return "LoginForm";
	}
}
