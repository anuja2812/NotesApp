package com.example.NotesApp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.NotesApp.model.User;
import com.example.NotesApp.service.UserService;

import jakarta.servlet.http.HttpSession;

import org.springframework.ui.Model;

@Controller
public class AuthController {

	private final UserService userService;
	
	public AuthController(UserService userService) {
		this.userService=userService;
	}
	@GetMapping("/")
	public String welcome(){
		return "welcome";
	}
	
	@GetMapping("/register")
	public String showregisterform(Model model) {
		model.addAttribute("user",new User());
		return "register";
	}
	
	@PostMapping("/register")
	public String register(@ModelAttribute User user) {
		userService.saveUser(user);
		return "redirect:/login";
	}
	
	@GetMapping("/login")
	public String showloginform(Model model) {
		model.addAttribute("user",new User());
		return "login";
	}
	
	@PostMapping("/login")
	public String login(@ModelAttribute User user, HttpSession session, Model model) {
		User dbUser=userService.findByUsername(user.getUsername());
		if(dbUser !=null && dbUser.getPassword().equals(user.getPassword())) {
			session.setAttribute("user", dbUser);
			return "redirect:/notes";
		}
		model.addAttribute("error", "Invalid username or password");
		return "login";

	}
	
	@GetMapping("/logout")
	public String logout(HttpSession session) {
		session.invalidate();
		return "redirect:/";
	}
}
